package com.contabilidad.sistemacontabilidad.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.contabilidad.sistemacontabilidad.entity.Moneda;

public interface MonedaRepository extends JpaRepository<Moneda,Long>{

}