package com.contabilidad.sistemacontabilidad.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.contabilidad.sistemacontabilidad.entity.TipoCuenta;
import com.contabilidad.sistemacontabilidad.repository.TipoCuentaRepository;

@Service
public class TipoCuentaService {

    private final TipoCuentaRepository repository;

    public TipoCuentaService(TipoCuentaRepository repository) {
        this.repository = repository;
    }

    public List<TipoCuenta> listar() {
        return repository.findAll();
    }

    public void guardar(TipoCuenta tipoCuenta) {
        repository.save(tipoCuenta);
    }

    public TipoCuenta buscar(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

}