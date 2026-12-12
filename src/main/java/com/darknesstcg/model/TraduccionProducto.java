package com.darknesstcg.model;

public class TraduccionProducto extends AbstractValueObject{
    private Long idTraduccion;
    private Long idProducto;
    private Long idIdioma;
    private String nombre;
    private String descripcion;

    public TraduccionProducto() {}

    public Long getIdTraduccion() { return idTraduccion; }
    public void setIdTraduccion(Long idTraduccion) { this.idTraduccion = idTraduccion; }

    public Long getIdProducto() { return idProducto; }
    public void setIdProducto(Long idProducto) { this.idProducto = idProducto; }

    public Long getIdIdioma() { return idIdioma; }
    public void setIdIdioma(Long idIdioma) { this.idIdioma = idIdioma; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}