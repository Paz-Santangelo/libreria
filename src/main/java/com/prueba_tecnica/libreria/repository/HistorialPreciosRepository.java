package com.prueba_tecnica.libreria.repository;

import com.prueba_tecnica.libreria.model.HistorialPrecios;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface HistorialPreciosRepository extends JpaRepository<HistorialPrecios, Long> {

    Optional<HistorialPrecios> findByProductoIdAndFechaHastaIsNull(Long productoId);

    List<HistorialPrecios> findByProductoIdOrderByFechaDesdeDesc(Long productoId);

}


