package com.contabilidad.sistemacontabilidad.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.contabilidad.sistemacontabilidad.dto.TasaCambiariaWsResponse;
import com.contabilidad.sistemacontabilidad.entity.Moneda;
import com.contabilidad.sistemacontabilidad.repository.MonedaRepository;

@Service
public class MonedaService {

    private static final Logger log = LoggerFactory.getLogger(MonedaService.class);

    /** Moneda local respecto a la cual se calculan todas las tasas cambiarias. */
    private static final String MONEDA_BASE_LOCAL = "DOP";

    /** URL del Servicio Web Público de Tasa Cambiaria (no requiere llave de acceso). */
    private static final String URL_WS_TASA_CAMBIARIA = "https://open.er-api.com/v6/latest/USD";

    private final MonedaRepository repository;
    private final RestTemplate restTemplate;

    public MonedaService(MonedaRepository repository, RestTemplate restTemplate){
        this.repository=repository;
        this.restTemplate=restTemplate;
    }

    public List<Moneda> listar(){
        return repository.findAll();
    }

    public void guardar(Moneda moneda){
        repository.save(moneda);
    }

    public Moneda buscar(Long id){
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Long id){
        repository.deleteById(id);
    }

    /**
     * Interfaz con el Servicio Web Público de Tasa Cambiaria: consulta las tasas
     * actuales (base USD) y actualiza el campo "Última Tasa Cambiaria" de cada
     * moneda registrada, expresado respecto al Peso Dominicano (DOP).
     *
     * @return cantidad de monedas actualizadas
     * @throws IllegalStateException si el WS público no pudo ser consultado
     */
    public int actualizarTasasDesdeWS(){

        TasaCambiariaWsResponse respuesta;

        try{
            respuesta = restTemplate.getForObject(URL_WS_TASA_CAMBIARIA, TasaCambiariaWsResponse.class);
        }catch(RestClientException e){
            log.error("No se pudo consultar el WS público de tasa cambiaria", e);
            throw new IllegalStateException("No se pudo conectar con el Servicio Web Público de Tasa Cambiaria. Intente nuevamente más tarde.");
        }

        if(respuesta == null || !"success".equalsIgnoreCase(respuesta.getResult()) || respuesta.getRates() == null){
            throw new IllegalStateException("El Servicio Web Público de Tasa Cambiaria devolvió una respuesta inválida.");
        }

        Map<String, BigDecimal> tasasRespectoUSD = respuesta.getRates();
        BigDecimal dopPorUsd = tasasRespectoUSD.get(MONEDA_BASE_LOCAL);

        if(dopPorUsd == null){
            throw new IllegalStateException("El WS público no incluyó una tasa para " + MONEDA_BASE_LOCAL + ".");
        }

        int actualizadas = 0;

        for(Moneda moneda : repository.findAll()){

            String codigo = moneda.getCodigoIso();

            if(codigo == null || codigo.isBlank()){
                continue; // moneda sin código ISO configurado: se omite
            }

            codigo = codigo.trim().toUpperCase();

            if(codigo.equals(MONEDA_BASE_LOCAL)){
                moneda.setUltimaTasaCambiaria(BigDecimal.ONE);
                repository.save(moneda);
                actualizadas++;
                continue;
            }

            BigDecimal tasaMonedaPorUsd = tasasRespectoUSD.get(codigo);

            if(tasaMonedaPorUsd == null || tasaMonedaPorUsd.compareTo(BigDecimal.ZERO) == 0){
                log.warn("El WS público no incluyó tasa para el código {}, se omite", codigo);
                continue;
            }

            // 1 unidad de "codigo" = (dopPorUsd / tasaMonedaPorUsd) DOP
            BigDecimal nuevaTasa = dopPorUsd.divide(tasaMonedaPorUsd, 4, RoundingMode.HALF_UP);

            moneda.setUltimaTasaCambiaria(nuevaTasa);
            repository.save(moneda);
            actualizadas++;
        }

        return actualizadas;
    }

}