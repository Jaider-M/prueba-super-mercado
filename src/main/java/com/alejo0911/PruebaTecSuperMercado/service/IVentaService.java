package com.alejo0911.PruebaTecSuperMercado.service;

import java.util.List;

import com.alejo0911.PruebaTecSuperMercado.dto.VentaDTO;

public interface IVentaService {
    List<VentaDTO> traerVentas();
    VentaDTO crearVenta(VentaDTO ventaDto);
    VentaDTO actualizarVenta(Long id, VentaDTO ventaDto);
    void eliminarVenta(Long id);
}
