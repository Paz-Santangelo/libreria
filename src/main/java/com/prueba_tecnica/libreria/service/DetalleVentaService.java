package com.prueba_tecnica.libreria.service;

import com.prueba_tecnica.libreria.dto.request.DetalleVentaRequestDTO;
import com.prueba_tecnica.libreria.dto.response.DetalleVentaPrivadoResponseDTO;
import com.prueba_tecnica.libreria.dto.response.DetalleVentaPublicoResponseDTO;
import com.prueba_tecnica.libreria.mapper.DetalleVentaMapper;
import com.prueba_tecnica.libreria.model.DetalleVenta;
import com.prueba_tecnica.libreria.model.HistorialPrecios;
import com.prueba_tecnica.libreria.model.Producto;
import com.prueba_tecnica.libreria.model.Venta;
import com.prueba_tecnica.libreria.repository.DetalleVentaRepository;
import com.prueba_tecnica.libreria.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DetalleVentaService implements IDetalleVentaService {

    private final DetalleVentaRepository detalleVentaRepository;
    private final IProductoService productoService;
    private final IHistorialPreciosService historialPreciosService;
    private final IStockSucursalService stockSucursalService;
    private final DetalleVentaMapper detalleVentaMapper;

    @Override
    public DetalleVenta crearDetalleVenta(DetalleVentaRequestDTO detalleVentaDto, Venta venta, Long sucursalId) {
        // 1. Busca el producto — lanza excepción si no existe
        Producto producto = productoService.buscarProductoPorId(detalleVentaDto.getProductoId());

        // Obtiene el precio vigente al momento de la venta y quede constatado en el detalle,
        // así se mantienen las estadísticas de forma correcta, sin que nos preocupe si cambia el precio en el futuro
        HistorialPrecios precioVigente = historialPreciosService.obtenerPrecioVigente(producto.getId());

        // 3. Calcula el subtotal en base al precio de venta y la cantidad
        BigDecimal subtotal = precioVigente.getPrecioVenta()
                .multiply(BigDecimal.valueOf(detalleVentaDto.getCantidad()));

        // 4. Arma la entidad DetalleVenta con todos sus datos
        DetalleVenta detalle = new DetalleVenta();
        detalle.setProducto(producto);
        detalle.setVenta(venta);
        detalle.setCantidad(detalleVentaDto.getCantidad());
        detalle.setPrecioUnitarioCosto(precioVigente.getPrecioCosto());
        detalle.setPrecioUnitarioVenta(precioVigente.getPrecioVenta());
        detalle.setSubtotal(subtotal);

        // Descontar Stock de la sucursal que corresponde
        stockSucursalService.descontarStock(producto.getId(), sucursalId, detalleVentaDto.getCantidad());

        // 6. Persiste el detalle y lo retorna para que VentaService pueda calcular el total
        return detalleVentaRepository.save(detalle);
    }

    @Override
    public List<DetalleVenta> crearDetalles(List<DetalleVentaRequestDTO> items, Venta venta, Long sucursalId) {
        return items.stream()
                .map(item -> crearDetalleVenta(item, venta, sucursalId))
                .toList();
    }

    @Override
    public DetalleVentaPublicoResponseDTO reemplazarDetalle(Long idDetalle, DetalleVentaRequestDTO detalleVentaDto, Long sucursalId) {
        DetalleVenta detalleExistente = detalleVentaRepository.findById(idDetalle)
                .orElseThrow(() -> new ResourceNotFoundException("Detalle de venta no encontrado con ID: " + idDetalle));

        // 2. Como el cliente devuelve el producto, se restaura el stock del mismo en la sucursal
        stockSucursalService.sumarStock(detalleExistente.getProducto().getId(), sucursalId, detalleExistente.getCantidad());

        // 4. Busca el nuevo producto — lanza excepción si no existe
        Producto nuevoProd = productoService.buscarProductoPorId(detalleVentaDto.getProductoId());

        // 5. Obtiene el precio vigente del nuevo producto al momento del cambio
        HistorialPrecios precioVigente = historialPreciosService.obtenerPrecioVigente(nuevoProd.getId());

        // 6. Calcula el nuevo subtotal
        BigDecimal nuevoSubtotal = precioVigente.getPrecioVenta().multiply(BigDecimal.valueOf(detalleVentaDto.getCantidad()));

        // 7. Actualiza el detalle existente con los datos del nuevo producto
        detalleExistente.setProducto(nuevoProd);
        detalleExistente.setCantidad(detalleVentaDto.getCantidad());
        detalleExistente.setPrecioUnitarioCosto(precioVigente.getPrecioCosto());
        detalleExistente.setPrecioUnitarioVenta(precioVigente.getPrecioVenta());
        detalleExistente.setSubtotal(nuevoSubtotal);

        // 8. Descuenta el stock del nuevo producto en la sucursal
        stockSucursalService.descontarStock(nuevoProd.getId(), sucursalId, detalleVentaDto.getCantidad());

        // 9. Persiste el detalle actualizado y lo mapea a DetalleVentaPublicoResponseDTO
        return detalleVentaMapper.toPublicoDTO(detalleVentaRepository.save(detalleExistente));
    }

    @Override
    public List<DetalleVentaPrivadoResponseDTO> obtenerDetallesPorVentaPrivado(Long idVenta) {
        return detalleVentaRepository.findByVentaId(idVenta)
                .stream()
                .map(detalle -> {
                    DetalleVentaPrivadoResponseDTO dto = detalleVentaMapper.toPrivadoDTO(detalle);
                    BigDecimal ganancia = detalle.getPrecioUnitarioVenta()
                            .subtract(detalle.getPrecioUnitarioCosto())
                            .multiply(BigDecimal.valueOf(detalle.getCantidad()));
                    dto.setGanancia(ganancia);
                    return dto;
                }).toList();
    }
}
