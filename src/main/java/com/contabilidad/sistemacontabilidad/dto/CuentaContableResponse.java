package com.contabilidad.sistemacontabilidad.dto;

public class CuentaContableResponse {

    private Long id;
    private String codigo;
    private String nombre;
    private boolean permiteTransacciones;
    private String estado;

    public CuentaContableResponse() { }

    public CuentaContableResponse(Long id, String codigo, String nombre,
                                   boolean permiteTransacciones, String estado) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.permiteTransacciones = permiteTransacciones;
        this.estado = estado;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public boolean isPermiteTransacciones() { return permiteTransacciones; }
    public void setPermiteTransacciones(boolean permiteTransacciones) { this.permiteTransacciones = permiteTransacciones; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

}
