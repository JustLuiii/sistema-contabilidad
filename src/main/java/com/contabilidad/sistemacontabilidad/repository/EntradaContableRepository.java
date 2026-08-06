package com.contabilidad.sistemacontabilidad.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import com.contabilidad.sistemacontabilidad.entity.EntradaContable;

public interface EntradaContableRepository extends JpaRepository<EntradaContable,Long>,
        JpaSpecificationExecutor<EntradaContable>{

}