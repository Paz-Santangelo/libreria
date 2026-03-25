package com.prueba_tecnica.libreria.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class VentaPublicaResponseDTO extends VentaBaseResponseDTO {
    private List<DetalleVentaPublicoResponseDTO> items;
}
