package com.darknesstcg.model;

public class Rareza extends AbstractValueObject{
    private int idRareza;
    private String nombre;

    public Rareza() {}

    public int getIdRareza() { return idRareza; }
    public void setIdRareza(int idRareza) { this.idRareza = idRareza; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}