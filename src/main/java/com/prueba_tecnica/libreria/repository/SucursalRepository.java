package com.prueba_tecnica.libreria.repository;

import com.prueba_tecnica.libreria.model.Sucursal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SucursalRepository extends JpaRepository<Sucursal, Long> {
}
