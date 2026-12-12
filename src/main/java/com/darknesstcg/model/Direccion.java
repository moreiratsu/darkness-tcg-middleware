package com.darknesstcg.model;

public class Direccion extends AbstractValueObject{
    private Long idDireccion;
    private Long idUsuario;
    private Long idLocalidad;
    private String calleNumero;
    private String pisoPuerta;
    private boolean esPrincipal;

    public Direccion() {}

    public Long getIdDireccion() { return idDireccion; }
    public void setIdDireccion(Long idDireccion) { this.idDireccion = idDireccion; }

    public Long getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }

    public Long getIdLocalidad() { return idLocalidad; }
    public void setIdLocalidad(Long idLocalidad) { this.idLocalidad = idLocalidad; }

    public String getCalleNumero() { return calleNumero; }
    public void setCalleNumero(String calleNumero) { this.calleNumero = calleNumero; }

    public String getPisoPuerta() { return pisoPuerta; }
    public void setPisoPuerta(String pisoPuerta) { this.pisoPuerta = pisoPuerta; }

    public boolean isEsPrincipal() { return esPrincipal; }
    public void setEsPrincipal(boolean esPrincipal) { this.esPrincipal = esPrincipal; }
}