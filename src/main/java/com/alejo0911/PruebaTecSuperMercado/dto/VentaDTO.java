package com.alejo0911.PruebaTecSuperMercado.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VentaDTO {

    // Datos de la venta
    private Long id;
    private LocalDate fecha;
    private String estado;

    // Datos de la sucursal
    private Long idSucursal;
    
    // Lista de detalles
    private List<DetalleVentaDTO> detalle;
    
    // Total de la venta
    private Double total;

    
}
