package com.prueba_tecnica.libreria.controller;

import com.prueba_tecnica.libreria.dto.request.SucursalRequestDTO;
import com.prueba_tecnica.libreria.dto.response.SucursalResponseDTO;
import com.prueba_tecnica.libreria.service.ISucursalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/sucursales")
public class SucursalController {

    private final ISucursalService sucursalService;

    @GetMapping
    public ResponseEntity<List<SucursalResponseDTO>> traerTodasLasSucursales() {
        return ResponseEntity.ok().body(sucursalService.traerSucursales());
    }

    @GetMapping("/{idSucursal}")
    public ResponseEntity<SucursalResponseDTO> traerSucursal(@PathVariable Long idSucursal) {
        return ResponseEntity.ok().body(sucursalService.traerSucursal(idSucursal));
    }

    @PostMapping
    public ResponseEntity<SucursalResponseDTO> crearSucursal(@Valid @RequestBody SucursalRequestDTO sucursalDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(sucursalService.crearSucursal(sucursalDto));
    }

    @PutMapping("/{idSucursal}")
    public ResponseEntity<SucursalResponseDTO> actualizarSucursal(@PathVariable Long idSucursal, @Valid @RequestBody SucursalRequestDTO sucursalDto) {
        return ResponseEntity.ok().body(sucursalService.actualizarSucursal(idSucursal, sucursalDto));
    }

    @DeleteMapping("/{idSucursal}")
    public ResponseEntity<String> eliminarSucursal(@PathVariable Long idSucursal) {
        sucursalService.eliminarSucursal(idSucursal);
        return ResponseEntity.ok("Sucursal eliminada exitosamente.");
    }
}
