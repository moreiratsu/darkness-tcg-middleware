package com.darknesstcg.model;

public class Expansion extends AbstractValueObject{
    private int idExpansion;
    private String nombre;
    private String codigoSet;

    public Expansion() {}

    public int getIdExpansion() { return idExpansion; }
    public void setIdExpansion(int idExpansion) { this.idExpansion = idExpansion; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCodigoSet() { return codigoSet; }
    public void setCodigoSet(String codigoSet) { this.codigoSet = codigoSet; }
}