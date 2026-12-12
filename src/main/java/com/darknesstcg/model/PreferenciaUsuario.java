package com.darknesstcg.model;

public class PreferenciaUsuario extends AbstractValueObject{
    private Long idPreferencia;
    private Long idUsuario;
    private Long idIdioma;
    private String tema;

    public PreferenciaUsuario() {}

    public Long getIdPreferencia() { return idPreferencia; }
    public void setIdPreferencia(Long idPreferencia) { this.idPreferencia = idPreferencia; }

    public Long getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }

    public Long getIdIdioma() { return idIdioma; }
    public void setIdIdioma(Long idIdioma) { this.idIdioma = idIdioma; }

    public String getTema() { return tema; }
    public void setTema(String tema) { this.tema = tema; }
}