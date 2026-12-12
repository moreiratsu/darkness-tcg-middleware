package com.darknesstcg.model;

public class TipoProducto extends AbstractValueObject{
    private int idTipo;
    private String nombre;

    public TipoProducto() {}

    public int getIdTipo() { return idTipo; }
    public void setIdTipo(int idTipo) { this.idTipo = idTipo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}