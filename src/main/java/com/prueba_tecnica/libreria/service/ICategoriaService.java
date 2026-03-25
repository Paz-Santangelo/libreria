package com.prueba_tecnica.libreria.service;

import com.prueba_tecnica.libreria.dto.request.CategoriaRequestDTO;
import com.prueba_tecnica.libreria.dto.response.CategoriaResponseDTO;
import com.prueba_tecnica.libreria.model.Categoria;

import java.util.List;

public interface ICategoriaService {

    List<CategoriaResponseDTO> traerCategorias();

    CategoriaResponseDTO traerCategoria(Long idCategoria);

    CategoriaResponseDTO crearCategoria(CategoriaRequestDTO categoriaRequestDto);

    CategoriaResponseDTO actualizarCategoria(Long idCategoria, CategoriaRequestDTO categoriaRequestDto);

    void eliminarCategoria(Long idCategoria);

    List<CategoriaResponseDTO> buscarCategoriasPorNombre(String nombre);

    Categoria buscarCategoria(Long idCategoria);

    Categoria resolverCategoria(Long categoriaId, String categoriaNombre);
}
