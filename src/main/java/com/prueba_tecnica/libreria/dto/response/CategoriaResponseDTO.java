package com.prueba_tecnica.libreria.dto.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class CategoriaResponseDTO {
    private Long id;
    private String nombre;
    private String descripcion;
}
