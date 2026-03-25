package com.prueba_tecnica.libreria.service;

import com.prueba_tecnica.libreria.dto.request.CategoriaRequestDTO;
import com.prueba_tecnica.libreria.dto.response.CategoriaResponseDTO;
import com.prueba_tecnica.libreria.exception.RecursoYaExisteException;
import com.prueba_tecnica.libreria.exception.ResourceNotFoundException;
import com.prueba_tecnica.libreria.mapper.CategoriaMapper;
import com.prueba_tecnica.libreria.model.Categoria;
import com.prueba_tecnica.libreria.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaService implements ICategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final CategoriaMapper categoriaMapper;

    @Override
    public List<CategoriaResponseDTO> traerCategorias() {
        return categoriaRepository.findAll()
                .stream()
                .map(categoriaMapper::toDTO)
                .toList();
    }

    @Override
    public CategoriaResponseDTO traerCategoria(Long idCategoria) {
        return categoriaMapper.toDTO(buscarCategoria(idCategoria));
    }

    @Override
    public CategoriaResponseDTO crearCategoria(CategoriaRequestDTO categoriaRequestDto) {
        categoriaRepository.findByNombreIgnoreCase(categoriaRequestDto.getNombre())
                .ifPresent(categoria -> {
                    throw new RecursoYaExisteException("Ya existe una categoría con el nombre '" + categoria.getNombre() + "'");
                });

        Categoria categoriaEntidad = categoriaMapper.toEntity(categoriaRequestDto);
        return categoriaMapper.toDTO(categoriaRepository.save(categoriaEntidad));
    }

    @Override
    public CategoriaResponseDTO actualizarCategoria(Long idCategoria, CategoriaRequestDTO categoriaRequestDto) {
        Categoria categoriaEncontrada = buscarCategoria(idCategoria);
        categoriaMapper.updateEntityFromDTO(categoriaRequestDto, categoriaEncontrada);
        return categoriaMapper.toDTO(categoriaRepository.save(categoriaEncontrada));
    }

    @Override
    public void eliminarCategoria(Long idCategoria) {
        buscarCategoria(idCategoria);
        categoriaRepository.deleteById(idCategoria);
    }

    @Override
    public List<CategoriaResponseDTO> buscarCategoriasPorNombre(String nombre) {
        return categoriaRepository.findByNombreSimilar(nombre)
                .stream()
                .map(categoriaMapper::toDTO)
                .toList();
    }

    @Override
    public Categoria buscarCategoria(Long idCategoria) {
        return categoriaRepository.findById(idCategoria)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria no encontrada."));
    }

    @Override
    public Categoria resolverCategoria(Long categoriaId, String categoriaNombre) {
        if (categoriaId != null) {
            return buscarCategoria(categoriaId);
        }
        if (categoriaNombre != null && !categoriaNombre.isBlank()) {
            return categoriaRepository.findByNombreIgnoreCase(categoriaNombre)
                    .orElseGet(() -> {
                        Categoria nueva = new Categoria();
                        nueva.setNombre(categoriaNombre);
                        return categoriaRepository.save(nueva);
                    });
        }
        throw new IllegalArgumentException("Debe indicar una categoría existente (categoriaId) o el nombre de una nueva (categoriaNombre).");
    }

}
