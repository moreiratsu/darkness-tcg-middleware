package com.darknesstcg.model;

public class Rareza extends AbstractValueObject{
    private Long idRareza;
    private String nombre;

    public Rareza() {}

    public Long getIdRareza() { return idRareza; }
    public void setIdRareza(Long idRareza) { this.idRareza = idRareza; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}