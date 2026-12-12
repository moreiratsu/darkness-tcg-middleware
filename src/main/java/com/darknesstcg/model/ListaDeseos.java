package com.darknesstcg.model;

import java.time.LocalDateTime;

public class ListaDeseos extends AbstractValueObject{
    private int idListaDeseos;
    private int idUsuario;
    private int idProducto;
    private LocalDateTime fechaAgregado;

    public ListaDeseos() {}

    public int getIdListaDeseos() { return idListaDeseos; }
    public void setIdListaDeseos(int idListaDeseos) { this.idListaDeseos = idListaDeseos; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }

    public LocalDateTime getFechaAgregado() { return fechaAgregado; }
    public void setFechaAgregado(LocalDateTime fechaAgregado) { this.fechaAgregado = fechaAgregado; }
}