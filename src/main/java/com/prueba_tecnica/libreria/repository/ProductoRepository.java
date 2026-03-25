package com.prueba_tecnica.libreria.repository;

import com.prueba_tecnica.libreria.model.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    @EntityGraph(attributePaths = {"historialPrecios", "stockPorSucursal", "stockPorSucursal.sucursal", "categoria"})
    @Query("""
            SELECT DISTINCT p FROM Producto p
            JOIN p.stockPorSucursal s
            JOIN p.historialPrecios h
            WHERE s.sucursal.id = :sucursalId
            AND h.fechaHasta IS NULL
            AND (:nombre IS NULL OR LOWER(p.nombre) LIKE LOWER(CONCAT('%', :nombre, '%')))
            AND (:marca IS NULL OR LOWER(p.marca) LIKE LOWER(CONCAT('%', :marca, '%')))
            AND (:categoriaId IS NULL OR p.categoria.id = :categoriaId)
            """)
    Page<Producto> findBySucursalConFiltros(@Param("sucursalId") Long sucursalId,
                                            @Param("nombre") String nombre,
                                            @Param("marca") String marca,
                                            @Param("categoriaId") Long categoriaId,
                                            Pageable pageable);
}
