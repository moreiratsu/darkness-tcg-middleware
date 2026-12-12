package com.darknesstcg.model;

public class TraduccionProducto extends AbstractValueObject{
    private int idTraduccion;
    private int idProducto;
    private int idIdioma;
    private String nombre;
    private String descripcion;

    public TraduccionProducto() {}

    public int getIdTraduccion() { return idTraduccion; }
    public void setIdTraduccion(int idTraduccion) { this.idTraduccion = idTraduccion; }

    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }

    public int getIdIdioma() { return idIdioma; }
    public void setIdIdioma(int idIdioma) { this.idIdioma = idIdioma; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}