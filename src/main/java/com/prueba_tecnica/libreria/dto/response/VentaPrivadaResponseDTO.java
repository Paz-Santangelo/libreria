package com.prueba_tecnica.libreria.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class VentaPrivadaResponseDTO extends VentaBaseResponseDTO {
    private BigDecimal gananciaTotal;
    private List<DetalleVentaPrivadoResponseDTO> items;
}
