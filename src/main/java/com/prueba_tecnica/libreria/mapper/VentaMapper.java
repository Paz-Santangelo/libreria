package com.prueba_tecnica.libreria.mapper;

import com.prueba_tecnica.libreria.dto.request.VentaRequestDTO;
import com.prueba_tecnica.libreria.dto.response.VentaPrivadaResponseDTO;
import com.prueba_tecnica.libreria.dto.response.VentaPublicaResponseDTO;
import com.prueba_tecnica.libreria.dto.response.VentaResumenDTO;
import com.prueba_tecnica.libreria.model.Venta;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VentaMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "sucursal", ignore = true)
    @Mapping(target = "detallesVentas", ignore = true)
    @Mapping(target = "total", ignore = true)
    @Mapping(target = "fecha", ignore = true)
    @Mapping(target = "hora", ignore = true)
    Venta toEntity(VentaRequestDTO dto);

    @Mapping(target = "nombreSucursal", source = "sucursal.nombre")
    @Mapping(target = "items", ignore = true)
    VentaPublicaResponseDTO toPublicDTO(Venta venta);

    @Mapping(target = "nombreSucursal", source = "sucursal.nombre")
    @Mapping(target = "items", ignore = true)
    @Mapping(target = "gananciaTotal", ignore = true)
    VentaPrivadaResponseDTO toPrivateDTO(Venta venta);

    @Mapping(target = "nombreSucursal", source = "sucursal.nombre")
    VentaResumenDTO toResumenDTO(Venta venta);
}
