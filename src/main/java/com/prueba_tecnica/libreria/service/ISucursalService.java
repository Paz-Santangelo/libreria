package com.prueba_tecnica.libreria.service;

import com.prueba_tecnica.libreria.dto.request.SucursalRequestDTO;
import com.prueba_tecnica.libreria.dto.response.SucursalResponseDTO;
import com.prueba_tecnica.libreria.model.Sucursal;

import java.util.List;

public interface ISucursalService {

    List<SucursalResponseDTO> traerSucursales();

    SucursalResponseDTO traerSucursal(Long id);

    SucursalResponseDTO crearSucursal(SucursalRequestDTO sucursalDto);

    SucursalResponseDTO actualizarSucursal(Long idSucursal, SucursalRequestDTO sucursalDto);

    void eliminarSucursal(Long id);

    Sucursal buscarSucursal(Long idSucursal);

}
