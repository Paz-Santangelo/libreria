package com.prueba_tecnica.libreria.service;

import com.prueba_tecnica.libreria.dto.request.DetalleVentaRequestDTO;
import com.prueba_tecnica.libreria.dto.response.DetalleVentaPrivadoResponseDTO;
import com.prueba_tecnica.libreria.dto.response.DetalleVentaPublicoResponseDTO;
import com.prueba_tecnica.libreria.model.DetalleVenta;
import com.prueba_tecnica.libreria.model.Venta;

import java.util.List;

public interface IDetalleVentaService {

    DetalleVenta crearDetalleVenta(DetalleVentaRequestDTO detalleVentaDto, Venta venta, Long sucursalId);

    List<DetalleVenta> crearDetalles(List<DetalleVentaRequestDTO> items, Venta venta, Long sucursalId);

    DetalleVentaPublicoResponseDTO reemplazarDetalle(Long idDetalle, DetalleVentaRequestDTO detalleVentaDto, Long sucursalId);

    List<DetalleVentaPrivadoResponseDTO> obtenerDetallesPorVentaPrivado(Long idVenta);
}
