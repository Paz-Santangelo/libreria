package com.prueba_tecnica.libreria.controller;

import com.prueba_tecnica.libreria.dto.request.CategoriaRequestDTO;
import com.prueba_tecnica.libreria.dto.response.CategoriaResponseDTO;
import com.prueba_tecnica.libreria.service.ICategoriaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final ICategoriaService categoriaService;

    @GetMapping
    public ResponseEntity<List<CategoriaResponseDTO>> traerCategorias() {
        return ResponseEntity.ok().body(categoriaService.traerCategorias());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaResponseDTO> traerCategoria(@PathVariable Long id) {
        return ResponseEntity.ok().body(categoriaService.traerCategoria(id));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<CategoriaResponseDTO>> buscarCategoriasPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok().body(categoriaService.buscarCategoriasPorNombre(nombre));
    }

    @PostMapping
    public ResponseEntity<CategoriaResponseDTO> crearCategoria(@Valid @RequestBody CategoriaRequestDTO categoriaRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(categoriaService.crearCategoria(categoriaRequestDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaResponseDTO> actualizarCategoria(@PathVariable Long id,
                                                                    @Valid @RequestBody CategoriaRequestDTO categoriaRequestDTO) {
        return ResponseEntity.ok().body(categoriaService.actualizarCategoria(id, categoriaRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarCategoria(@PathVariable Long id) {
        categoriaService.eliminarCategoria(id);
        return ResponseEntity.ok("Categoria eliminada exitosamente.");
    }
}
