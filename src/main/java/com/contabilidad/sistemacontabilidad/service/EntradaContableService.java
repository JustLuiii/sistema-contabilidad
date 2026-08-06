package com.contabilidad.sistemacontabilidad.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.contabilidad.sistemacontabilidad.dto.EntradaContableRequest;
import com.contabilidad.sistemacontabilidad.entity.Auxiliar;
import com.contabilidad.sistemacontabilidad.entity.CuentaContable;
import com.contabilidad.sistemacontabilidad.entity.EntradaContable;
import com.contabilidad.sistemacontabilidad.entity.Estado;
import com.contabilidad.sistemacontabilidad.repository.AuxiliarRepository;
import com.contabilidad.sistemacontabilidad.repository.CuentaContableRepository;
import com.contabilidad.sistemacontabilidad.repository.EntradaContableRepository;

@Service
public class EntradaContableService {

    private final EntradaContableRepository repository;
    private final CuentaContableRepository cuentaRepository;
    private final AuxiliarRepository auxiliarRepository;

    public EntradaContableService(EntradaContableRepository repository,
                                   CuentaContableRepository cuentaRepository,
                                   AuxiliarRepository auxiliarRepository){
        this.repository=repository;
        this.cuentaRepository=cuentaRepository;
        this.auxiliarRepository=auxiliarRepository;
    }

    public List<EntradaContable> listar(){
        return repository.findAll();
    }

    public void guardar(EntradaContable entrada){
        repository.save(entrada);
    }

    public EntradaContable buscar(Long id){
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Long id){
        repository.deleteById(id);
    }

    /**
     * Registro automático de Asiento Contable vía WS ("Forma 2" acordada con
     * el profesor): recibe una sola línea con Cuenta_DB, Cuenta_CR y Monto,
     * y genera automáticamente las dos líneas contables (débito y crédito)
     * agrupadas bajo el mismo número de asiento. La fecha y el estado se
     * asignan por el sistema; el grupo auxiliar no los envía.
     *
     * @return las 2 líneas generadas: [0]=línea de débito, [1]=línea de crédito
     * @throws IllegalArgumentException si el auxiliar o alguna cuenta no
     *         existen, están inactivos, no permiten transacciones, o si se
     *         intenta debitar y acreditar la misma cuenta.
     */
    public List<EntradaContable> registrarAsientoDesdeAuxiliar(EntradaContableRequest request){

        Auxiliar auxiliar = auxiliarRepository.findById(request.getAuxiliarId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe un Auxiliar con id " + request.getAuxiliarId()));

        if(auxiliar.getEstado() != Estado.ACTIVO){
            throw new IllegalArgumentException("El Auxiliar '" + auxiliar.getNombre() + "' está inactivo");
        }

        if(request.getCuentaDebitoId().equals(request.getCuentaCreditoId())){
            throw new IllegalArgumentException("La cuenta a debitar y la cuenta a acreditar no pueden ser la misma");
        }

        CuentaContable cuentaDebito = obtenerCuentaValida(request.getCuentaDebitoId());
        CuentaContable cuentaCredito = obtenerCuentaValida(request.getCuentaCreditoId());

        LocalDate fechaSistema = LocalDate.now();

        EntradaContable lineaDebito = new EntradaContable();
        lineaDebito.setFecha(fechaSistema);
        lineaDebito.setDescripcion(request.getDescripcion());
        lineaDebito.setCuenta(cuentaDebito);
        lineaDebito.setAuxiliar(auxiliar);
        lineaDebito.setDebito(request.getMonto());
        lineaDebito.setCredito(BigDecimal.ZERO);
        lineaDebito.setEstado(Estado.ACTIVO);
        lineaDebito = repository.save(lineaDebito);

        // El número de asiento agrupa ambas líneas; se usa el id de la
        // primera línea generada como identificador del asiento.
        Long numeroAsiento = lineaDebito.getId();
        lineaDebito.setNumeroAsiento(numeroAsiento);
        lineaDebito = repository.save(lineaDebito);

        EntradaContable lineaCredito = new EntradaContable();
        lineaCredito.setNumeroAsiento(numeroAsiento);
        lineaCredito.setFecha(fechaSistema);
        lineaCredito.setDescripcion(request.getDescripcion());
        lineaCredito.setCuenta(cuentaCredito);
        lineaCredito.setAuxiliar(auxiliar);
        lineaCredito.setDebito(BigDecimal.ZERO);
        lineaCredito.setCredito(request.getMonto());
        lineaCredito.setEstado(Estado.ACTIVO);
        lineaCredito = repository.save(lineaCredito);

        return List.of(lineaDebito, lineaCredito);
    }

    private CuentaContable obtenerCuentaValida(Long cuentaId){

        CuentaContable cuenta = cuentaRepository.findById(cuentaId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe una Cuenta Contable con id " + cuentaId));

        if(cuenta.getEstado() != Estado.ACTIVO){
            throw new IllegalArgumentException("La Cuenta '" + cuenta.getNombre() + "' está inactiva");
        }

        if(!cuenta.isPermiteTransacciones()){
            throw new IllegalArgumentException(
                    "La Cuenta '" + cuenta.getNombre() + "' no permite transacciones directas (es una cuenta mayor/agrupadora)");
        }

        return cuenta;
    }

    /**
     * Consulta por criterios: Entradas Contables filtradas por cuenta, auxiliar,
     * rango de fechas y/o estado. Cualquier criterio puede omitirse (null).
     */
    public List<EntradaContable> buscarPorCriterios(Long cuentaId, Long auxiliarId,
                                                      LocalDate fechaDesde, LocalDate fechaHasta,
                                                      Estado estado){

        Specification<EntradaContable> spec = Specification.where(null);

        if(cuentaId != null){
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("cuenta").get("id"), cuentaId));
        }

        if(auxiliarId != null){
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("auxiliar").get("id"), auxiliarId));
        }

        if(fechaDesde != null){
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(root.get("fecha"), fechaDesde));
        }

        if(fechaHasta != null){
            spec = spec.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(root.get("fecha"), fechaHasta));
        }

        if(estado != null){
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("estado"), estado));
        }

        return repository.findAll(spec);
    }

}