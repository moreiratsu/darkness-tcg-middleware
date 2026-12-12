package com.darknesstcg.model;

public class Provincia extends AbstractValueObject{
    private Long idProvincia;
    private Long idPais;
    private String nombre;

    public Provincia() {}

    public Long getIdProvincia() { return idProvincia; }
    public void setIdProvincia(Long idProvincia) { this.idProvincia = idProvincia; }

    public Long getIdPais() { return idPais; }
    public void setIdPais(Long idPais) { this.idPais = idPais; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}