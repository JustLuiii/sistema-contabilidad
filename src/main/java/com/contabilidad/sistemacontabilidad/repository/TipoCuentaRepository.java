package com.contabilidad.sistemacontabilidad.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.contabilidad.sistemacontabilidad.entity.TipoCuenta;

public interface TipoCuentaRepository extends JpaRepository<TipoCuenta, Long>{

}