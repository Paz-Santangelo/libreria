package com.prueba_tecnica.libreria.mapper;

import com.prueba_tecnica.libreria.dto.request.CategoriaRequestDTO;
import com.prueba_tecnica.libreria.dto.response.CategoriaResponseDTO;
import com.prueba_tecnica.libreria.model.Categoria;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {

    Categoria toEntity(CategoriaRequestDTO dto);

    CategoriaResponseDTO toDTO(Categoria categoria);

    void updateEntityFromDTO(CategoriaRequestDTO dto, @MappingTarget Categoria categoria);
}
