package com.darknesstcg.model;

public class Pais extends AbstractValueObject{
    private Long idPais;
    private String nombre;

    public Pais() {}

    public Long getIdPais() { return idPais; }
    public void setIdPais(Long idPais) { this.idPais = idPais; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}