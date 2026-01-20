package com.alejo0911.PruebaTecSuperMercado.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alejo0911.PruebaTecSuperMercado.dto.ProductoDTO;
import com.alejo0911.PruebaTecSuperMercado.exception.NotFoundException;
import com.alejo0911.PruebaTecSuperMercado.mapper.Mapper;
import com.alejo0911.PruebaTecSuperMercado.model.Producto;
import com.alejo0911.PruebaTecSuperMercado.repository.ProductoRepository;

@Service
public class ProductoService implements IProductoService {

    @Autowired
    private ProductoRepository repo;

    @Override
    public List<ProductoDTO> traerProducto() {
        return repo.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public ProductoDTO crearProducto(ProductoDTO productoDto) {
        Producto prod = Producto.builder()
            .nombre(productoDto.getNombre())
            .categoria(productoDto.getCategoria())
            .precio(productoDto.getPrecio())
            .cantidad(productoDto.getCantidad())
            .build();

        return Mapper.toDTO(repo.save(prod));
    }

    @Override
    public ProductoDTO actualizarProducto(Long id, ProductoDTO productoDTO) {
        Producto prod = repo.findById(id)
        .orElseThrow(() -> new NotFoundException("Producto no encontrado"));

        prod.setNombre(productoDTO.getNombre());
        prod.setCategoria(productoDTO.getCategoria());
        prod.setCantidad(productoDTO.getCantidad());
        prod.setPrecio(productoDTO.getPrecio());

        return Mapper.toDTO(repo.save(prod));
    }

    @Override
    public void eliminarProducto(Long id) {
        if(!repo.existsById(id)) {
            throw new NotFoundException("Producto no encontrado para eliminarlo");
        }

        repo.deleteById(id);
    }
    
}
