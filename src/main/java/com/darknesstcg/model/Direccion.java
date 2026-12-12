package com.darknesstcg.model;

public class Direccion extends AbstractValueObject{
    private int idDireccion;
    private int idUsuario;
    private int idLocalidad;
    private String calleNumero;
    private String pisoPuerta;
    private boolean esPrincipal;

    public Direccion() {}

    public int getIdDireccion() { return idDireccion; }
    public void setIdDireccion(int idDireccion) { this.idDireccion = idDireccion; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public int getIdLocalidad() { return idLocalidad; }
    public void setIdLocalidad(int idLocalidad) { this.idLocalidad = idLocalidad; }

    public String getCalleNumero() { return calleNumero; }
    public void setCalleNumero(String calleNumero) { this.calleNumero = calleNumero; }

    public String getPisoPuerta() { return pisoPuerta; }
    public void setPisoPuerta(String pisoPuerta) { this.pisoPuerta = pisoPuerta; }

    public boolean isEsPrincipal() { return esPrincipal; }
    public void setEsPrincipal(boolean esPrincipal) { this.esPrincipal = esPrincipal; }
}