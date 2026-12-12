package com.darknesstcg.model;

public class MetodoPago extends AbstractValueObject{
    private Long idMetodoPago;
    private String nombre;
    private boolean activo;

    public MetodoPago() {}

    public Long getIdMetodoPago() { return idMetodoPago; }
    public void setIdMetodoPago(Long idMetodoPago) { this.idMetodoPago = idMetodoPago; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}