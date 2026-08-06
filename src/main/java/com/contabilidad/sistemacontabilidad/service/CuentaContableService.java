package com.contabilidad.sistemacontabilidad.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.contabilidad.sistemacontabilidad.entity.CuentaContable;
import com.contabilidad.sistemacontabilidad.repository.CuentaContableRepository;

@Service
public class CuentaContableService {

    private final CuentaContableRepository repository;

    public CuentaContableService(CuentaContableRepository repository){
        this.repository=repository;
    }

    public List<CuentaContable> listar(){
        return repository.findAll();
    }

    public void guardar(CuentaContable cuenta){
        repository.save(cuenta);
    }

    public CuentaContable buscar(Long id){
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Long id){
        repository.deleteById(id);
    }

}