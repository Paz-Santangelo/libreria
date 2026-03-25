package com.prueba_tecnica.libreria.mapper;

import com.prueba_tecnica.libreria.dto.request.ProductoRequestDTO;
import com.prueba_tecnica.libreria.dto.response.ProductoPrivadoResponseDTO;
import com.prueba_tecnica.libreria.dto.response.ProductoPublicoResponseDTO;
import com.prueba_tecnica.libreria.model.Producto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "categoria", ignore = true)
    @Mapping(target = "historialPrecios", ignore = true)
    @Mapping(target = "stockPorSucursal", ignore = true)
    Producto toEntity(ProductoRequestDTO dto);

    @Mapping(target = "precioVenta", ignore = true)
    @Mapping(target = "hayStock", ignore = true)
    ProductoPublicoResponseDTO toPublicoDTO(Producto producto);

    @Mapping(target = "precioCosto", ignore = true)
    @Mapping(target = "precioVenta", ignore = true)
    @Mapping(target = "stock", ignore = true)
    @Mapping(target = "stockMinimo", ignore = true)
    @Mapping(target = "nombreSucursal", ignore = true)
    ProductoPrivadoResponseDTO toPrivadoDTO(Producto producto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "categoria", ignore = true)
    @Mapping(target = "historialPrecios", ignore = true)
    @Mapping(target = "stockPorSucursal", ignore = true)
    void updateEntityFromDTO(ProductoRequestDTO dto, @MappingTarget Producto producto);
}
