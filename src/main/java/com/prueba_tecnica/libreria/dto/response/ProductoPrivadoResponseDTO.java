package com.prueba_tecnica.libreria.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductoPrivadoResponseDTO extends ProductoBaseResponseDTO {
    private BigDecimal precioCosto;
    private String nombreSucursal;
    private Integer stock;
    private Integer stockMinimo;
}
