package com.prueba_tecnica.libreria.controller;

import com.prueba_tecnica.libreria.dto.request.ProductoRequestDTO;
import com.prueba_tecnica.libreria.dto.response.ProductoPrivadoResponseDTO;
import com.prueba_tecnica.libreria.dto.response.ProductoPublicoResponseDTO;
import com.prueba_tecnica.libreria.service.IProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/productos")
public class ProductoController {

    private final IProductoService productoService;

    @GetMapping("/privado")
    public ResponseEntity<Page<ProductoPrivadoResponseDTO>> traerTodosProductosPrivados(@RequestParam(required = false) String nombre,
                                                                                        @RequestParam(required = false) String marca,
                                                                                        @RequestParam(required = false) Long categoriaId,
                                                                                        @PageableDefault(size = 20, sort = "nombre") Pageable pageable) {
        return ResponseEntity.ok(productoService.traerTodosProductosPrivados(nombre, marca, categoriaId, pageable));
    }

    @GetMapping("/sucursal/{idSucursal}")
    public ResponseEntity<Page<ProductoPublicoResponseDTO>> traerProductosPorSucursal(@PathVariable Long idSucursal,
                                                                                      @RequestParam(required = false) String nombre,
                                                                                      @RequestParam(required = false) String marca,
                                                                                      @RequestParam(required = false) Long categoriaId,
                                                                                      @PageableDefault(size = 12, sort = "nombre") Pageable pageable) {
        return ResponseEntity.ok(productoService.traerTodosProductosPublicosPorSucursal(idSucursal, nombre, marca, categoriaId, pageable));
    }

    @GetMapping("/{idProducto}/sucursal/{idSucursal}")
    public ResponseEntity<ProductoPublicoResponseDTO> traerProductoPublico(@PathVariable Long idProducto,
                                                                           @PathVariable Long idSucursal) {
        return ResponseEntity.ok(productoService.traerProductoPublico(idProducto, idSucursal));
    }

    // Privado
    @GetMapping("/{idProducto}/privado/sucursal/{idSucursal}")
    public ResponseEntity<ProductoPrivadoResponseDTO> traerProductoPrivadoPorId(@PathVariable Long idProducto,
                                                                                @PathVariable Long idSucursal) {
        return ResponseEntity.ok(productoService.traerProducto(idProducto, idSucursal));
    }

    @PostMapping
    public ResponseEntity<ProductoPrivadoResponseDTO> crearProducto(@Valid @RequestBody ProductoRequestDTO productoDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productoService.crearProducto(productoDto));
    }

    @PutMapping("/{idProducto}")
    public ResponseEntity<ProductoPrivadoResponseDTO> actualizarProducto(@PathVariable Long idProducto, @Valid @RequestBody ProductoRequestDTO productoDto) {
        return ResponseEntity.ok(productoService.actualizarProducto(idProducto, productoDto));
    }

    @PatchMapping("/{idProducto}/sucursal/{idSucursal}/stock")
    public ResponseEntity<String> sumarStock(@PathVariable Long idProducto,
                                             @PathVariable Long idSucursal,
                                             @RequestParam Integer cantidad) {
        productoService.sumarStock(idProducto, idSucursal, cantidad);
        return ResponseEntity.ok("Stock actualizado exitosamente.");
    }

    @DeleteMapping("/{idProducto}")
    public ResponseEntity<String> eliminarProducto(@PathVariable Long idProducto) {
        productoService.eliminarProducto(idProducto);
        return ResponseEntity.ok("Producto eliminado exitosamente.");
    }
}
