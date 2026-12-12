package com.darknesstcg.model;

public class PreferenciaUsuario extends AbstractValueObject{
    private int idPreferencia;
    private int idUsuario;
    private int idIdioma;
    private String tema;

    public PreferenciaUsuario() {}

    public int getIdPreferencia() { return idPreferencia; }
    public void setIdPreferencia(int idPreferencia) { this.idPreferencia = idPreferencia; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public int getIdIdioma() { return idIdioma; }
    public void setIdIdioma(int idIdioma) { this.idIdioma = idIdioma; }

    public String getTema() { return tema; }
    public void setTema(String tema) { this.tema = tema; }
}