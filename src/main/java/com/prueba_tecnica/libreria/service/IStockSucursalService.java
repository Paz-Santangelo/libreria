package com.prueba_tecnica.libreria.service;

import com.prueba_tecnica.libreria.model.Producto;
import com.prueba_tecnica.libreria.model.StockSucursal;
import com.prueba_tecnica.libreria.model.Sucursal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IStockSucursalService {

    void inicializarStock(Producto producto, Sucursal sucursal, Integer stockInicial, Integer stockMinimo);

    void descontarStock(Long productoId, Long sucursalId, Integer cantidad);

    void sumarStock(Long productoId, Long sucursalId, Integer cantidad);

    StockSucursal obtenerStockPorProductoYSucursal(Long productoId, Long sucursalId);

    List<StockSucursal> obtenerStockPorProducto(Long productoId);

    List<StockSucursal> obtenerStockCritico();

    Page<StockSucursal> traerTodosLosStocks(String nombre, String marca, Long categoriaId, Pageable pageable);

}
