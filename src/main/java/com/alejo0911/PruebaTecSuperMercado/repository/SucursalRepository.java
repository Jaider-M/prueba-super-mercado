package com.alejo0911.PruebaTecSuperMercado.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alejo0911.PruebaTecSuperMercado.model.Sucursal;

@Repository
public interface SucursalRepository extends JpaRepository<Sucursal, Long> {} 
