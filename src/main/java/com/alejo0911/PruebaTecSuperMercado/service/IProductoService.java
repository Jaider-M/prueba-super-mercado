package com.alejo0911.PruebaTecSuperMercado.service;

import java.util.List;

import com.alejo0911.PruebaTecSuperMercado.dto.ProductoDTO;

public interface IProductoService {
    List<ProductoDTO> traerProducto();
    ProductoDTO crearProducto(ProductoDTO productoDto);
    ProductoDTO actualizarProducto(Long id, ProductoDTO productoDTO);
    void eliminarProducto(Long id);
} 
