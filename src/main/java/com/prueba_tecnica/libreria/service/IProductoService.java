package com.prueba_tecnica.libreria.service;

import com.prueba_tecnica.libreria.dto.request.ProductoRequestDTO;
import com.prueba_tecnica.libreria.dto.response.ProductoPrivadoResponseDTO;
import com.prueba_tecnica.libreria.dto.response.ProductoPublicoResponseDTO;
import com.prueba_tecnica.libreria.model.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IProductoService {

    Page<ProductoPublicoResponseDTO> traerTodosProductosPublicosPorSucursal(Long idSucursal, String nombre, String marca, Long categoriaId, Pageable pageable);

    Page<ProductoPrivadoResponseDTO> traerTodosProductosPrivados(String nombre, String marca, Long categoriaId, Pageable pageable);

    ProductoPublicoResponseDTO traerProductoPublico(Long idProducto, Long sucursalId);

    ProductoPrivadoResponseDTO traerProducto(Long idProducto, Long sucursalId);

    ProductoPrivadoResponseDTO crearProducto(ProductoRequestDTO productoRequestDto);

    ProductoPrivadoResponseDTO actualizarProducto(Long idProducto, ProductoRequestDTO productoRequestDto);

    void eliminarProducto(Long idProducto);

    void sumarStock(Long productoId, Long sucursalId, Integer cantidad);

    Producto buscarProductoPorId(Long idProducto);
}
