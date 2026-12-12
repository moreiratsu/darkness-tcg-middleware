package com.darknesstcg.model;

public class Idioma extends AbstractValueObject{
    private Long idIdioma;
    private String codigo;
    private String nombre;

    public Idioma() {}

    public Long getIdIdioma() { return idIdioma; }
    public void setIdIdioma(Long idIdioma) { this.idIdioma = idIdioma; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}