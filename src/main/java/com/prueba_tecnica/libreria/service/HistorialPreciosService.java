package com.prueba_tecnica.libreria.service;

import com.prueba_tecnica.libreria.exception.ResourceNotFoundException;
import com.prueba_tecnica.libreria.model.HistorialPrecios;
import com.prueba_tecnica.libreria.model.Producto;
import com.prueba_tecnica.libreria.repository.HistorialPreciosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HistorialPreciosService implements IHistorialPreciosService {

    private final HistorialPreciosRepository historialPreciosRepository;

    @Override
    public void crearPrecioInicial(Producto producto, BigDecimal precioCosto, BigDecimal precioVenta, String motivo) {
        HistorialPrecios historialPrecios = new HistorialPrecios();
        historialPrecios.setProducto(producto);
        historialPrecios.setPrecioCosto(precioCosto);
        historialPrecios.setPrecioVenta(precioVenta);
        historialPrecios.setFechaDesde(LocalDate.now());
        historialPrecios.setFechaHasta(null); // null = precio vigente actualmente
        historialPrecios.setMotivo(motivo);
        historialPreciosRepository.save(historialPrecios);
    }

    @Override
    public void actualizarPrecio(Producto producto, BigDecimal nuevoPrecioCosto, BigDecimal nuevoPrecioVenta, String motivo) {
        cerrarPrecioVigente(producto.getId());
        crearPrecioInicial(producto, nuevoPrecioCosto, nuevoPrecioVenta, motivo);
    }

    @Override
    public HistorialPrecios obtenerPrecioVigente(Long productoId) {
        return historialPreciosRepository.findByProductoIdAndFechaHastaIsNull(productoId)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró un precio vigente para el producto con ID: " + productoId));
    }

    private void cerrarPrecioVigente(Long productoId) {
        historialPreciosRepository.findByProductoIdAndFechaHastaIsNull(productoId)
                .ifPresent(precioVigente -> {
                    precioVigente.setFechaHasta(LocalDate.now());
                    historialPreciosRepository.save(precioVigente);
                });
    }
}
