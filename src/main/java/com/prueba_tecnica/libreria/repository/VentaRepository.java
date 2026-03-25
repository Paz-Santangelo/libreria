package com.prueba_tecnica.libreria.repository;

import com.prueba_tecnica.libreria.model.Venta;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;

public interface VentaRepository extends JpaRepository<Venta, Long> {

    @Query("""
            SELECT v FROM Venta v
            WHERE (:sucursalId IS NULL OR v.sucursal.id = :sucursalId)
            AND (:metodoPago IS NULL OR LOWER(v.metodoPago) = LOWER(:metodoPago))
            AND (:desde IS NULL OR v.fecha >= :desde)
            AND (:hasta IS NULL OR v.fecha <= :hasta)
            """)
    Page<Venta> filtrarVentas(@Param("sucursalId") Long sucursalId,
                              @Param("metodoPago") String metodoPago,
                              @Param("desde") LocalDate desde,
                              @Param("hasta") LocalDate hasta,
                              Pageable pageable);
}
