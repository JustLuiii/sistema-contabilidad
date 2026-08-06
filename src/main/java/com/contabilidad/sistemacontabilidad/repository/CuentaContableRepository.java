package com.contabilidad.sistemacontabilidad.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.contabilidad.sistemacontabilidad.entity.CuentaContable;

public interface CuentaContableRepository extends JpaRepository<CuentaContable,Long>{

}