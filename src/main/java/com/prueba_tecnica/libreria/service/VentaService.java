package com.prueba_tecnica.libreria.service;

import com.prueba_tecnica.libreria.dto.request.DetalleVentaRequestDTO;
import com.prueba_tecnica.libreria.dto.request.VentaRequestDTO;
import com.prueba_tecnica.libreria.dto.response.DetalleVentaPrivadoResponseDTO;
import com.prueba_tecnica.libreria.dto.response.VentaPrivadaResponseDTO;
import com.prueba_tecnica.libreria.dto.response.VentaPublicaResponseDTO;
import com.prueba_tecnica.libreria.dto.response.VentaResumenDTO;
import com.prueba_tecnica.libreria.exception.PlazoCambioVencidoException;
import com.prueba_tecnica.libreria.exception.ResourceNotFoundException;
import com.prueba_tecnica.libreria.mapper.VentaMapper;
import com.prueba_tecnica.libreria.model.DetalleVenta;
import com.prueba_tecnica.libreria.model.Sucursal;
import com.prueba_tecnica.libreria.model.Venta;
import com.prueba_tecnica.libreria.mapper.DetalleVentaMapper;
import com.prueba_tecnica.libreria.repository.VentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VentaService implements IVentaService {

    private final VentaRepository ventaRepository;
    private final ISucursalService sucursalService;
    private final IDetalleVentaService detalleVentaService;
    private final VentaMapper ventaMapper;
    private final DetalleVentaMapper detalleVentaMapper;

    @Override
    @Transactional
    public VentaPublicaResponseDTO crearVenta(VentaRequestDTO ventaRequestDto) {
        // 1. Busca la sucursal — lanza excepción si no existe
        Sucursal sucursalEncontrada = sucursalService.buscarSucursal(ventaRequestDto.getSucursalId());

        // 2. Mapea los campos básicos del request a la entidad (metodoPago, descuento)
        Venta venta = ventaMapper.toEntity(ventaRequestDto);
        venta.setSucursal(sucursalEncontrada);
        venta.setTotal(BigDecimal.ZERO); // Temporal — se recalcula después de procesar los detalles

        // 3. Primera persistencia necesaria para que los detalles puedan referenciar el id de la venta
        Venta ventaGuardada = ventaRepository.save(venta);

        // 4. Delega la creación y persistencia de todos los detalles a DetalleVentaService (SRP)
        List<DetalleVenta> detallesGuardados = detalleVentaService.crearDetalles(ventaRequestDto.getItems(),
                ventaGuardada, ventaRequestDto.getSucursalId()
        );

        // 5. Calcula el total bruto sumando los subtotales de cada detalle
        BigDecimal totalBruto = detallesGuardados.stream()
                .map(DetalleVenta::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 6. Aplica el descuento si corresponde (ej: 10.0 → totalBruto * 90 / 100)
        double descuento = ventaRequestDto.getDescuento() != null ? ventaRequestDto.getDescuento() : 0.0;
        BigDecimal totalFinal = totalBruto
                .multiply(BigDecimal.valueOf(100 - descuento))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        // 7. Actualiza el total real en la venta y persiste nuevamente
        ventaGuardada.setTotal(totalFinal);
        ventaGuardada.setDetallesVentas(detallesGuardados);
        Venta ventaFinal = ventaRepository.save(ventaGuardada);

        // 8. Mapea a DTO público y construye la lista de ítems para el response
        VentaPublicaResponseDTO ventaPublicaDto = ventaMapper.toPublicDTO(ventaFinal);
        ventaPublicaDto.setItems(detalleVentaMapper.toPublicoDTOList(detallesGuardados));

        return ventaPublicaDto;
    }

    @Override
    @Transactional
    public VentaPublicaResponseDTO actualizarVenta(Long idVenta, Long idDetalle, DetalleVentaRequestDTO detalleVentaDto) {
        // 1. Busca la venta — lanza excepción si no existe
        Venta venta = ventaRepository.findById(idVenta)
                .orElseThrow(() -> new ResourceNotFoundException("Venta no encontrada con ID: " + idVenta));

        // 2. Verifica que no hayan pasado más de 3 días desde la venta
        if (LocalDate.now().isAfter(venta.getFecha().plusDays(3)))
            throw new PlazoCambioVencidoException("El plazo de 3 días para modificar la venta ha vencido.");

        // 3. Delega el intercambio a DetalleVentaService — restaura stock anterior y descuenta el nuevo
        detalleVentaService.reemplazarDetalle(idDetalle, detalleVentaDto, venta.getSucursal().getId());

        // 4. Recalcula el total con los detalles actualizados
        BigDecimal totalBruto = venta.getDetallesVentas().stream()
                .map(DetalleVenta::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        double descuento = venta.getDescuento() != null ? venta.getDescuento() : 0.0;
        BigDecimal totalFinal = totalBruto
                .multiply(BigDecimal.valueOf(100 - descuento))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        // 5. Persiste la venta con el total recalculado
        venta.setTotal(totalFinal);
        Venta ventaActualizada = ventaRepository.save(venta);

        // 6. Mapea a DTO público con los detalles actualizados
        VentaPublicaResponseDTO response = ventaMapper.toPublicDTO(ventaActualizada);
        response.setItems(detalleVentaMapper.toPublicoDTOList(ventaActualizada.getDetallesVentas()));

        return response;
    }

    @Override
    public VentaPrivadaResponseDTO traerVentaPorId(Long idVenta) {
        Venta venta = ventaRepository.findById(idVenta)
                .orElseThrow(() -> new ResourceNotFoundException("Venta no encontrada con ID: " + idVenta));

        VentaPrivadaResponseDTO ventaDto = ventaMapper.toPrivateDTO(venta);

        // Obtiene los detalles privados con la ganancia calculada por ítem
        List<DetalleVentaPrivadoResponseDTO> itemsPrivados = detalleVentaService.obtenerDetallesPorVentaPrivado(idVenta);
        ventaDto.setItems(itemsPrivados);

        // Calcula la gananciaTotal sumando la ganancia de cada ítem
        BigDecimal gananciaTotal = itemsPrivados.stream()
                .map(DetalleVentaPrivadoResponseDTO::getGanancia)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        ventaDto.setGananciaTotal(gananciaTotal);

        return ventaDto;
    }

    @Override
    public Page<VentaResumenDTO> filtrarVentas(Long sucursalId, String metodoPago, LocalDate desde, LocalDate hasta, Pageable pageable) {
        return ventaRepository.filtrarVentas(sucursalId, metodoPago, desde, hasta, pageable)
                .map(ventaMapper::toResumenDTO);
    }
}
