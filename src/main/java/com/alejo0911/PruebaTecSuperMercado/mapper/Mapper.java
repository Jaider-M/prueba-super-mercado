package com.alejo0911.PruebaTecSuperMercado.mapper;

import java.util.stream.Collectors;

import com.alejo0911.PruebaTecSuperMercado.dto.DetalleVentaDTO;
import com.alejo0911.PruebaTecSuperMercado.dto.ProductoDTO;
import com.alejo0911.PruebaTecSuperMercado.dto.SucursalDTO;
import com.alejo0911.PruebaTecSuperMercado.dto.VentaDTO;
import com.alejo0911.PruebaTecSuperMercado.model.Producto;
import com.alejo0911.PruebaTecSuperMercado.model.Sucursal;
import com.alejo0911.PruebaTecSuperMercado.model.Venta;

public class Mapper {
    
    // Mapeo de Producto a ProductoDTO
    public static ProductoDTO toDTO(Producto p) {
        if(p == null) return null;

        return ProductoDTO.builder()
        .id(p.getId())
        .nombre(p.getNombre())
        .categoria(p.getCategoria())
        .precio(p.getPrecio())
        .cantidad(p.getCantidad())
        .build();
    }

    // Mapeo de Venta a ventaDTO
    public static VentaDTO toDTO(Venta v){
        if(v == null) return null;

        var detalle = v.getDetalle().stream().map(det ->
            DetalleVentaDTO.builder()
            .id(det.getProd().getId())
            .nombreProd(det.getProd().getNombre())
            .cantProd(det.getCantProd())
            .precio(det.getPrecio())
            .subtotal(det.getPrecio() * det.getCantProd())
            .build()
        ).collect(Collectors.toList());

        var total = detalle.stream()
            .map(DetalleVentaDTO::getSubtotal)
            .reduce(0.0, Double::sum);

        return VentaDTO.builder()
        .id(v.getId())
        .fecha(v.getFecha())
        .idSucursal(v.getSucursal().getId())
        .estado(v.getEstado())
        .detalle(detalle)
        .total(total)
        .build();
    } 

    // Mapeo de Sucursal a SucursalDTO
    public static SucursalDTO toDTO(Sucursal s) {
        if(s == null) return null;

        return SucursalDTO.builder()
        .id(s.getId())
        .nombre(s.getNombre())
        .direccion(s.getDireccion())
        .build();
    }
}
