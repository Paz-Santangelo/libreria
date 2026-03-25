package com.prueba_tecnica.libreria.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductoPublicoResponseDTO extends ProductoBaseResponseDTO {
    private Boolean hayStock;
}
