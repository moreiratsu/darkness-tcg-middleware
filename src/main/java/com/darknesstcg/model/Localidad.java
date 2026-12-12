package com.darknesstcg.model;

public class Localidad extends AbstractValueObject{
    private int idLocalidad;
    private int idProvincia;
    private int codMunicipio;
    private int dc;
    private String nombre;

    public Localidad() {}

    public int getIdLocalidad() { return idLocalidad; }
    public void setIdLocalidad(int idLocalidad) { this.idLocalidad = idLocalidad; }

    public int getIdProvincia() { return idProvincia; }
    public void setIdProvincia(int idProvincia) { this.idProvincia = idProvincia; }

    public int getCodMunicipio() { return codMunicipio; }
    public void setCodMunicipio(int codMunicipio) { this.codMunicipio = codMunicipio; }

    public int getDc() { return dc; }
    public void setDc(int dc) { this.dc = dc; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}