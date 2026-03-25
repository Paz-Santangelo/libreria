package com.prueba_tecnica.libreria.service;

import com.prueba_tecnica.libreria.exception.CantidadInvalidaException;
import com.prueba_tecnica.libreria.exception.ResourceNotFoundException;
import com.prueba_tecnica.libreria.exception.StockInsuficienteException;
import com.prueba_tecnica.libreria.model.Producto;
import com.prueba_tecnica.libreria.model.StockSucursal;
import com.prueba_tecnica.libreria.model.Sucursal;
import com.prueba_tecnica.libreria.repository.StockSucursalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockSucursalService implements IStockSucursalService {

    private final StockSucursalRepository stockSucursalRepository;

    @Override
    public void inicializarStock(Producto producto, Sucursal sucursal, Integer stockInicial, Integer stockMinimo) {
        StockSucursal stockSucursal = new StockSucursal();
        stockSucursal.setProducto(producto);
        stockSucursal.setSucursal(sucursal);
        stockSucursal.setStock(stockInicial);
        stockSucursal.setStockMinimo(stockMinimo);
        stockSucursalRepository.save(stockSucursal);
    }

    @Override
    public void descontarStock(Long productoId, Long sucursalId, Integer cantidad) {
        StockSucursal stockSucursal = obtenerStockPorProductoYSucursal(productoId, sucursalId);

        if (stockSucursal.getStock() < cantidad)
            throw new StockInsuficienteException("Stock insuficiente. Stock disponible: " + stockSucursal.getStock() + ", cantidad solicitada: " + cantidad);

        stockSucursal.setStock(stockSucursal.getStock() - cantidad);
        stockSucursalRepository.save(stockSucursal);
    }

    @Override
    public void sumarStock(Long productoId, Long sucursalId, Integer cantidad) {
        if (cantidad == null || cantidad <= 0)
            throw new CantidadInvalidaException("La cantidad a sumar debe ser mayor a 0.");

        StockSucursal stockSucursal = obtenerStockPorProductoYSucursal(productoId, sucursalId);

        stockSucursal.setStock(stockSucursal.getStock() + cantidad);
        stockSucursalRepository.save(stockSucursal);
    }

    @Override
    public StockSucursal obtenerStockPorProductoYSucursal(Long productoId, Long sucursalId) {
        return stockSucursalRepository.findByProductoIdAndSucursalId(productoId, sucursalId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No se encontró stock para el producto " + productoId + " en la sucursal " + sucursalId));
    }

    @Override
    public List<StockSucursal> obtenerStockPorProducto(Long productoId) {
        return stockSucursalRepository.findByProductoId(productoId);
    }

    @Override
    public List<StockSucursal> obtenerStockCritico() {
        return stockSucursalRepository.findStockCritico();
    }

    @Override
    public Page<StockSucursal> traerTodosLosStocks(String nombre, String marca, Long categoriaId, Pageable pageable) {
        return stockSucursalRepository.findAllConFiltros(nombre, marca, categoriaId, pageable);
    }

}
