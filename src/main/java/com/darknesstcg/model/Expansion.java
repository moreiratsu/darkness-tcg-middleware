package com.darknesstcg.model;

public class Expansion extends AbstractValueObject{
    private Long idExpansion;
    private String nombre;
    private String codigoSet;

    public Expansion() {}

    public Long getIdExpansion() { return idExpansion; }
    public void setIdExpansion(Long idExpansion) { this.idExpansion = idExpansion; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCodigoSet() { return codigoSet; }
    public void setCodigoSet(String codigoSet) { this.codigoSet = codigoSet; }
}