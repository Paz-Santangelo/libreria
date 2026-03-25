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
public abstract class ProductoBaseResponseDTO {
    private Long id;
    private String nombre;
    private String marca;
    private String descripcion;
    private BigDecimal precioVenta;
    private CategoriaResponseDTO categoria;
}

