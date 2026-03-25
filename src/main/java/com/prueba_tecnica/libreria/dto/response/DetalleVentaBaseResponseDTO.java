package com.prueba_tecnica.libreria.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public abstract class DetalleVentaBaseResponseDTO {
    private String nombreProducto;
    private String marcaProducto;
    private Integer cantidad;
    private BigDecimal precioUnitarioVenta;
    private BigDecimal subtotal;
}

