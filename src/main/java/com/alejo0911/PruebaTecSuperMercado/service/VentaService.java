package com.alejo0911.PruebaTecSuperMercado.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alejo0911.PruebaTecSuperMercado.dto.DetalleVentaDTO;
import com.alejo0911.PruebaTecSuperMercado.dto.VentaDTO;
import com.alejo0911.PruebaTecSuperMercado.exception.NotFoundException;
import com.alejo0911.PruebaTecSuperMercado.mapper.Mapper;
import com.alejo0911.PruebaTecSuperMercado.model.DetalleVenta;
import com.alejo0911.PruebaTecSuperMercado.model.Producto;
import com.alejo0911.PruebaTecSuperMercado.model.Sucursal;
import com.alejo0911.PruebaTecSuperMercado.model.Venta;
import com.alejo0911.PruebaTecSuperMercado.repository.ProductoRepository;
import com.alejo0911.PruebaTecSuperMercado.repository.SucursalRepository;
import com.alejo0911.PruebaTecSuperMercado.repository.VentaRepository;

@Service
public class VentaService implements IVentaService {

    @Autowired
    private VentaRepository ventarepo;

    @Autowired
    private ProductoRepository productoRepo;

    @Autowired
    private SucursalRepository sucursalRepo;

    @Override
    public List<VentaDTO> traerVentas() {
        return ventarepo.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public VentaDTO crearVenta(VentaDTO ventaDto) {
        if(ventaDto == null) throw new NotFoundException("VentaDTO es null");
        if(ventaDto.getIdSucursal() == null) throw new NotFoundException("Debe indicar la sucursal");
        if(ventaDto.getDetalle() == null || ventaDto.getDetalle().isEmpty()) 
            throw new NotFoundException("Debe incluir al menos un producto");

        // Buscar la sucursal
        Sucursal suc = sucursalRepo.findById(ventaDto.getIdSucursal()).orElse(null);
        
        if(suc == null) {
            throw new NotFoundException("Sucursal no encontrada");
        }

        //Crear la venta
        Venta vent = new Venta();
        vent.setFecha(ventaDto.getFecha());
        vent.setEstado(ventaDto.getEstado());
        vent.setSucursal(suc);
        vent.setTotal(ventaDto.getTotal());

        // La lista de detalles
        List<DetalleVenta> detalles = new ArrayList<>();
        Double totalCalculado = 0.0;

        for(DetalleVentaDTO detDTO : ventaDto.getDetalle()) {
            Producto p = productoRepo.findByNombre(detDTO.getNombreProd()).orElse(null);

            if(p == null) {
                throw new NotFoundException("Producto no encontrado " + detDTO.getNombreProd());
            }

            // Crear el detalle de la venta
            DetalleVenta detalleVent = new DetalleVenta();
            detalleVent.setProd(p);
            detalleVent.setPrecio(detDTO.getPrecio());
            detalleVent.setCantProd(detDTO.getCantProd());
            detalleVent.setVenta(vent);

            detalles.add(detalleVent);
            totalCalculado = totalCalculado + (detDTO.getPrecio() * detDTO.getCantProd());
        }

        // Seteamos la lista de detalle venta
        vent.setDetalle(detalles);

        // Guardamos en la BD
        return Mapper.toDTO(ventarepo.save(vent));
    }

    @Override
    public VentaDTO actualizarVenta(Long id, VentaDTO ventaDto) {
        Venta v = ventarepo.findById(id).orElse(null);

        if(v == null) throw new NotFoundException("Venta no encontrada");
        if(ventaDto.getFecha() != null) {
            v.setFecha(ventaDto.getFecha());
        }

        if(ventaDto.getEstado() != null) {
            v.setEstado(ventaDto.getEstado());
        }

        if(ventaDto.getTotal() != null) {
            v.setTotal(ventaDto.getTotal());
        }

        if(ventaDto.getIdSucursal() != null) {
            Sucursal suc = sucursalRepo.findById(ventaDto.getIdSucursal()).orElse(null);

            if(suc == null) throw new NotFoundException("Sucursal no encontrada");
            v.setSucursal(suc);
        }

        return Mapper.toDTO(ventarepo.save(v));
        
    }

    @Override
    public void eliminarVenta(Long id) {
        Venta v = ventarepo.findById(id).orElse(null);

        if(v == null) throw new NotFoundException("Venta no encontrada");

        ventarepo.delete(v);
    }
}
