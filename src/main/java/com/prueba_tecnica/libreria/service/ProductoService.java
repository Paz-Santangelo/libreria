package com.prueba_tecnica.libreria.service;

import com.prueba_tecnica.libreria.dto.request.ProductoRequestDTO;
import com.prueba_tecnica.libreria.dto.response.ProductoPrivadoResponseDTO;
import com.prueba_tecnica.libreria.dto.response.ProductoPublicoResponseDTO;
import com.prueba_tecnica.libreria.exception.ResourceNotFoundException;
import com.prueba_tecnica.libreria.mapper.ProductoMapper;
import com.prueba_tecnica.libreria.model.*;
import com.prueba_tecnica.libreria.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductoService implements IProductoService {

    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;
    private final ISucursalService sucursalService;
    private final ICategoriaService categoriaService;
    private final IStockSucursalService stockSucursalService;
    private final IHistorialPreciosService historialPreciosService;


    @Override
    public Page<ProductoPrivadoResponseDTO> traerTodosProductosPrivados(String nombre, String marca, Long categoriaId, Pageable pageable) {
        return stockSucursalService.traerTodosLosStocks(nombre, marca, categoriaId, pageable)
                .map(stock -> buildPrivadoDTO(stock.getProducto(), stock));
    }

    @Override
    public Page<ProductoPublicoResponseDTO> traerTodosProductosPublicosPorSucursal(Long idSucursal, String nombre, String marca, Long categoriaId, Pageable pageable) {
        return productoRepository.findBySucursalConFiltros(idSucursal, nombre, marca, categoriaId, pageable)
                .map(producto -> buildPublicoDTO(producto, idSucursal));
    }

    @Override
    public ProductoPrivadoResponseDTO traerProducto(Long idProducto, Long sucursalId) {
        Producto producto = buscarProductoPorId(idProducto);
        HistorialPrecios precioVigente = historialPreciosService.obtenerPrecioVigente(idProducto);
        StockSucursal stock = stockSucursalService.obtenerStockPorProductoYSucursal(idProducto, sucursalId);
        return buildPrivadoDTO(producto, precioVigente, stock);
    }

    @Override
    public ProductoPublicoResponseDTO traerProductoPublico(Long idProducto, Long sucursalId) {
        return buildPublicoDTO(buscarProductoPorId(idProducto), sucursalId);
    }

    @Override
    @Transactional
    public ProductoPrivadoResponseDTO crearProducto(ProductoRequestDTO dto) {
        Categoria categoria = categoriaService.resolverCategoria(dto.getCategoriaId(), dto.getCategoriaNombre());
        Sucursal sucursal = sucursalService.buscarSucursal(dto.getSucursalId());

        Producto producto = productoMapper.toEntity(dto);
        producto.setCategoria(categoria);
        Producto productoGuardado = productoRepository.save(producto);

        historialPreciosService.crearPrecioInicial(productoGuardado, dto.getPrecioCosto(), dto.getPrecioVenta(), dto.getMotivoPrecio());
        stockSucursalService.inicializarStock(productoGuardado, sucursal, dto.getStockInicial(), dto.getStockMinimo());

        HistorialPrecios precioInicial = historialPreciosService.obtenerPrecioVigente(productoGuardado.getId());
        StockSucursal stockInicial = stockSucursalService.obtenerStockPorProductoYSucursal(productoGuardado.getId(), sucursal.getId());
        return buildPrivadoDTO(productoGuardado, precioInicial, stockInicial);
    }

    @Override
    @Transactional
    public ProductoPrivadoResponseDTO actualizarProducto(Long idProducto, ProductoRequestDTO dto) {
        Producto productoEncontrado = productoRepository.findById(idProducto)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado."));

        productoMapper.updateEntityFromDTO(dto, productoEncontrado);

        Categoria categoria = categoriaService.resolverCategoria(dto.getCategoriaId(), dto.getCategoriaNombre());
        productoEncontrado.setCategoria(categoria);

        HistorialPrecios precioVigente = historialPreciosService.obtenerPrecioVigente(idProducto);
        boolean cambioPrecioCosto = dto.getPrecioCosto() != null && dto.getPrecioCosto().compareTo(precioVigente.getPrecioCosto()) != 0;
        boolean cambioPrecioVenta = dto.getPrecioVenta() != null && dto.getPrecioVenta().compareTo(precioVigente.getPrecioVenta()) != 0;

        if (cambioPrecioCosto || cambioPrecioVenta) {
            historialPreciosService.actualizarPrecio(
                    productoEncontrado,
                    dto.getPrecioCosto() != null ? dto.getPrecioCosto() : precioVigente.getPrecioCosto(),
                    dto.getPrecioVenta() != null ? dto.getPrecioVenta() : precioVigente.getPrecioVenta(),
                    dto.getMotivoPrecio()
            );
        }

        Producto guardado = productoRepository.save(productoEncontrado);
        HistorialPrecios precioActualizado = historialPreciosService.obtenerPrecioVigente(idProducto);
        StockSucursal stockActual = stockSucursalService.obtenerStockPorProductoYSucursal(idProducto, dto.getSucursalId());
        return buildPrivadoDTO(guardado, precioActualizado, stockActual);
    }

    @Override
    public void eliminarProducto(Long idProducto) {
        buscarProductoPorId(idProducto);
        productoRepository.deleteById(idProducto);
    }

    @Override
    public void sumarStock(Long productoId, Long sucursalId, Integer cantidad) {
        stockSucursalService.sumarStock(productoId, sucursalId, cantidad);
    }

    @Override
    public Producto buscarProductoPorId(Long idProducto) {
        return productoRepository.findById(idProducto)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado."));
    }

    // --- Métodos privados helper de construcción de DTOs ---

    private ProductoPrivadoResponseDTO buildPrivadoDTO(Producto producto, StockSucursal stock) {
        HistorialPrecios precioVigente = historialPreciosService.obtenerPrecioVigente(producto.getId());
        return buildPrivadoDTO(producto, precioVigente, stock);
    }

    private ProductoPrivadoResponseDTO buildPrivadoDTO(Producto producto, HistorialPrecios precioVigente, StockSucursal stock) {
        ProductoPrivadoResponseDTO dto = productoMapper.toPrivadoDTO(producto);
        dto.setPrecioCosto(precioVigente.getPrecioCosto());
        dto.setPrecioVenta(precioVigente.getPrecioVenta());
        dto.setStock(stock.getStock());
        dto.setStockMinimo(stock.getStockMinimo());
        dto.setNombreSucursal(stock.getSucursal().getNombre());
        return dto;
    }

    private ProductoPublicoResponseDTO buildPublicoDTO(Producto producto, Long sucursalId) {
        ProductoPublicoResponseDTO dto = productoMapper.toPublicoDTO(producto);
        dto.setPrecioVenta(historialPreciosService.obtenerPrecioVigente(producto.getId()).getPrecioVenta());
        dto.setHayStock(stockSucursalService.obtenerStockPorProductoYSucursal(producto.getId(), sucursalId).getStock() > 0);
        return dto;
    }
}
