package com.prueba_tecnica.libreria.mapper;

import com.prueba_tecnica.libreria.dto.response.DetalleVentaPrivadoResponseDTO;
import com.prueba_tecnica.libreria.dto.response.DetalleVentaPublicoResponseDTO;
import com.prueba_tecnica.libreria.model.DetalleVenta;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DetalleVentaMapper {

    @Mapping(target = "nombreProducto", source = "producto.nombre")
    @Mapping(target = "marcaProducto", source = "producto.marca")
    DetalleVentaPublicoResponseDTO toPublicoDTO(DetalleVenta detalle);

    List<DetalleVentaPublicoResponseDTO> toPublicoDTOList(List<DetalleVenta> detalles);

    @Mapping(target = "nombreProducto", source = "producto.nombre")
    @Mapping(target = "marcaProducto", source = "producto.marca")
    @Mapping(target = "ganancia", ignore = true)
    DetalleVentaPrivadoResponseDTO toPrivadoDTO(DetalleVenta detalle);

}
