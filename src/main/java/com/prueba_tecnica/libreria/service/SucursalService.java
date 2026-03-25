package com.prueba_tecnica.libreria.service;

import com.prueba_tecnica.libreria.dto.request.SucursalRequestDTO;
import com.prueba_tecnica.libreria.dto.response.SucursalResponseDTO;
import com.prueba_tecnica.libreria.exception.ResourceNotFoundException;
import com.prueba_tecnica.libreria.mapper.SucursalMapper;
import com.prueba_tecnica.libreria.model.Sucursal;
import com.prueba_tecnica.libreria.repository.SucursalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SucursalService implements ISucursalService {

    private final SucursalRepository sucursalRepository;
    private final SucursalMapper sucursalMapper;

    @Override
    public List<SucursalResponseDTO> traerSucursales() {
        return sucursalRepository.findAll()
                .stream()
                .map(sucursalMapper::toDTO)
                .toList();
    }

    @Override
    public SucursalResponseDTO traerSucursal(Long idSucursal) {
        return sucursalMapper.toDTO(buscarSucursal(idSucursal));
    }

    @Override
    public SucursalResponseDTO crearSucursal(SucursalRequestDTO sucursalDto) {
        Sucursal sucursal = sucursalMapper.toEntity(sucursalDto);
        return sucursalMapper.toDTO(sucursalRepository.save(sucursal));
    }

    @Override
    public SucursalResponseDTO actualizarSucursal(Long idSucursal, SucursalRequestDTO sucursalDto) {
        Sucursal sucursalEncontrada = buscarSucursal(idSucursal);
        sucursalMapper.updateEntityFromDTO(sucursalDto, sucursalEncontrada);
        return sucursalMapper.toDTO(sucursalRepository.save(sucursalEncontrada));
    }

    @Override
    public void eliminarSucursal(Long idSucursal) {
        buscarSucursal(idSucursal);
        sucursalRepository.deleteById(idSucursal);
    }

    @Override
    public Sucursal buscarSucursal(Long idSucursal) {
        return sucursalRepository.findById(idSucursal)
                .orElseThrow(() -> new ResourceNotFoundException("Sucursal no encontrada."));
    }
}
