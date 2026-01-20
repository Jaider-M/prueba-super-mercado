package com.alejo0911.PruebaTecSuperMercado.service;

import java.util.List;

import com.alejo0911.PruebaTecSuperMercado.dto.SucursalDTO;

public interface ISucursalService {
    List<SucursalDTO> traerSucursales();
    SucursalDTO crearSucursal(SucursalDTO SucursalDto);
    SucursalDTO actualizarSucursal(Long id, SucursalDTO SucursalDto);
    void eliminarSucursal(Long id);
}
