package com.prueba_tecnica.libreria.service;

import com.prueba_tecnica.libreria.dto.request.DetalleVentaRequestDTO;
import com.prueba_tecnica.libreria.dto.request.VentaRequestDTO;
import com.prueba_tecnica.libreria.dto.response.VentaPrivadaResponseDTO;
import com.prueba_tecnica.libreria.dto.response.VentaPublicaResponseDTO;
import com.prueba_tecnica.libreria.dto.response.VentaResumenDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;

public interface IVentaService {

    VentaPublicaResponseDTO crearVenta(VentaRequestDTO ventaRequestDto);

    VentaPublicaResponseDTO actualizarVenta(Long idVenta, Long idDetalle, DetalleVentaRequestDTO detalleVentaDto);

    VentaPrivadaResponseDTO traerVentaPorId(Long idVenta);

    Page<VentaResumenDTO> filtrarVentas(Long sucursalId, String metodoPago, LocalDate desde, LocalDate hasta, Pageable pageable);

}
