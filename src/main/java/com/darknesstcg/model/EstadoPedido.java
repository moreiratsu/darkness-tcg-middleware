package com.darknesstcg.model;

public class EstadoPedido extends AbstractValueObject{
    private int idEstado;
    private String nombre;
    private String descripcion;

    public EstadoPedido() {}

    public int getIdEstado() { return idEstado; }
    public void setIdEstado(int idEstado) { this.idEstado = idEstado; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}