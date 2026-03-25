package com.prueba_tecnica.libreria.mapper;

import com.prueba_tecnica.libreria.dto.request.SucursalRequestDTO;
import com.prueba_tecnica.libreria.dto.response.SucursalResponseDTO;
import com.prueba_tecnica.libreria.model.Sucursal;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface SucursalMapper {

    Sucursal toEntity(SucursalRequestDTO dto);

    SucursalResponseDTO toDTO(Sucursal sucursal);

    void updateEntityFromDTO(SucursalRequestDTO dto, @MappingTarget Sucursal sucursal);
}

