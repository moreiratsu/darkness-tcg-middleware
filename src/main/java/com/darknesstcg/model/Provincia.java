package com.darknesstcg.model;

public class Provincia extends AbstractValueObject{
    private int idProvincia;
    private int idPais;
    private String nombre;

    public Provincia() {}

    public int getIdProvincia() { return idProvincia; }
    public void setIdProvincia(int idProvincia) { this.idProvincia = idProvincia; }

    public int getIdPais() { return idPais; }
    public void setIdPais(int idPais) { this.idPais = idPais; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}