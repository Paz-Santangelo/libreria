package com.prueba_tecnica.libreria.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VentaRequestDTO {

    @NotNull(message = "La sucursal es obligatoria")
    private Long sucursalId;

    @NotBlank(message = "El método de pago es obligatorio")
    private String metodoPago;

    private Double descuento = 0.0;

    @NotEmpty(message = "La venta debe tener al menos un producto")
    private List<DetalleVentaRequestDTO> items;
}
