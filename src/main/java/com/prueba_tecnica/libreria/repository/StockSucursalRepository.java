package com.prueba_tecnica.libreria.repository;

import com.prueba_tecnica.libreria.model.StockSucursal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StockSucursalRepository extends JpaRepository<StockSucursal, Long> {

    Optional<StockSucursal> findByProductoIdAndSucursalId(Long productoId, Long sucursalId);

    List<StockSucursal> findByProductoId(Long productoId);

    @Query("SELECT s FROM StockSucursal s WHERE s.stock <= s.stockMinimo")
    List<StockSucursal> findStockCritico();

    @Query("""
            SELECT s FROM StockSucursal s
            JOIN FETCH s.producto p
            JOIN FETCH s.sucursal
            JOIN FETCH p.categoria
            WHERE (:nombre IS NULL OR LOWER(p.nombre) LIKE LOWER(CONCAT('%', :nombre, '%')))
            AND (:marca IS NULL OR LOWER(p.marca) LIKE LOWER(CONCAT('%', :marca, '%')))
            AND (:categoriaId IS NULL OR p.categoria.id = :categoriaId)
            """)
    Page<StockSucursal> findAllConFiltros(@Param("nombre") String nombre,
                                          @Param("marca") String marca,
                                          @Param("categoriaId") Long categoriaId,
                                          Pageable pageable);
}
