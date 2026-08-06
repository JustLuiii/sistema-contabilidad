package com.contabilidad.sistemacontabilidad.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.contabilidad.sistemacontabilidad.entity.Auxiliar;
import com.contabilidad.sistemacontabilidad.repository.AuxiliarRepository;

@Service
public class AuxiliarService {

    private final AuxiliarRepository repository;

    public AuxiliarService(AuxiliarRepository repository){
        this.repository=repository;
    }

    public List<Auxiliar> listar(){
        return repository.findAll();
    }

    public void guardar(Auxiliar auxiliar){
        repository.save(auxiliar);
    }

    public Auxiliar buscar(Long id){
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Long id){
        repository.deleteById(id);
    }

}