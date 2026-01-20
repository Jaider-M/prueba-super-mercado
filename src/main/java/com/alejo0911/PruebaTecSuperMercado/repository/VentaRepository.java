package com.alejo0911.PruebaTecSuperMercado.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alejo0911.PruebaTecSuperMercado.model.Venta;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {} 
