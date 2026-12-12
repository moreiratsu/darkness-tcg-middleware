package com.darknesstcg.model;

public class TipoProducto extends AbstractValueObject{
    private Long idTipo;
    private String nombre;

    public TipoProducto() {}

    public Long getIdTipo() { return idTipo; }
    public void setIdTipo(Long idTipo) { this.idTipo = idTipo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}