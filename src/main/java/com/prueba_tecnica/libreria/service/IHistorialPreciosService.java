package com.prueba_tecnica.libreria.service;

import com.prueba_tecnica.libreria.model.HistorialPrecios;
import com.prueba_tecnica.libreria.model.Producto;

import java.math.BigDecimal;
import java.util.List;

public interface IHistorialPreciosService {

    void crearPrecioInicial(Producto producto, BigDecimal precioCosto, BigDecimal precioVenta, String motivo);

    void actualizarPrecio(Producto producto, BigDecimal nuevoPrecioCosto, BigDecimal nuevoPrecioVenta, String motivo);

    HistorialPrecios obtenerPrecioVigente(Long productoId);
}
