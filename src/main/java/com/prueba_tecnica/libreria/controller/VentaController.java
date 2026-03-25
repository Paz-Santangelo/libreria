package com.prueba_tecnica.libreria.controller;

import com.prueba_tecnica.libreria.dto.request.DetalleVentaRequestDTO;
import com.prueba_tecnica.libreria.dto.request.VentaRequestDTO;
import com.prueba_tecnica.libreria.dto.response.VentaPrivadaResponseDTO;
import com.prueba_tecnica.libreria.dto.response.VentaPublicaResponseDTO;
import com.prueba_tecnica.libreria.dto.response.VentaResumenDTO;
import com.prueba_tecnica.libreria.service.IVentaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/ventas")
public class VentaController {

    private final IVentaService ventaService;

    @PostMapping
    public ResponseEntity<VentaPublicaResponseDTO> crearVenta(@Valid @RequestBody VentaRequestDTO ventaDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ventaService.crearVenta(ventaDto));
    }

    @PutMapping("/{idVenta}/detalle/{idDetalle}")
    public ResponseEntity<VentaPublicaResponseDTO> actualizarVenta(@PathVariable Long idVenta,
                                                                   @PathVariable Long idDetalle,
                                                                   @Valid @RequestBody DetalleVentaRequestDTO ventaDto) {
        return ResponseEntity.ok(ventaService.actualizarVenta(idVenta, idDetalle, ventaDto));
    }

    @GetMapping("/{idVenta}")
    public ResponseEntity<VentaPrivadaResponseDTO> obtenerVentaPorId(@PathVariable Long idVenta) {
        return ResponseEntity.ok(ventaService.traerVentaPorId(idVenta));
    }

    @GetMapping
    public ResponseEntity<Page<VentaResumenDTO>> filtrarVentas(@RequestParam(required = false) Long sucursalId,
                                                               @RequestParam(required = false) String metodoPago,
                                                               @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
                                                               @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta,
                                                               @PageableDefault(size = 10, sort = "fecha") Pageable pageable) {
        return ResponseEntity.ok(ventaService.filtrarVentas(sucursalId, metodoPago, desde, hasta, pageable));
    }
}
