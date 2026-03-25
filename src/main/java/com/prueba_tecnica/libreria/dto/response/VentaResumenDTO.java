package com.prueba_tecnica.libreria.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class VentaResumenDTO {
    private Long id;
    private LocalDate fecha;
    private String nombreSucursal;
    private String metodoPago;
    private BigDecimal total;
}
