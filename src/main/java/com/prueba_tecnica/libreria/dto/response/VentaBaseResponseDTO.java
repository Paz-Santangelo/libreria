package com.prueba_tecnica.libreria.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public abstract class VentaBaseResponseDTO {
    private Long id;
    private LocalDate fecha;
    private LocalTime hora;
    private String metodoPago;
    private Double descuento;
    private BigDecimal total;
    private String nombreSucursal;
}

