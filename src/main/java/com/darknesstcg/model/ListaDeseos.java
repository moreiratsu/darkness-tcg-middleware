package com.darknesstcg.model;

import java.time.LocalDateTime;

public class ListaDeseos extends AbstractValueObject{
    private Long idListaDeseos;
    private Long idUsuario;
    private Long idProducto;
    private LocalDateTime fechaAgregado;

    public ListaDeseos() {}

    public Long getIdListaDeseos() { return idListaDeseos; }
    public void setIdListaDeseos(Long idListaDeseos) { this.idListaDeseos = idListaDeseos; }

    public Long getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }

    public Long getIdProducto() { return idProducto; }
    public void setIdProducto(Long idProducto) { this.idProducto = idProducto; }

    public LocalDateTime getFechaAgregado() { return fechaAgregado; }
    public void setFechaAgregado(LocalDateTime fechaAgregado) { this.fechaAgregado = fechaAgregado; }
}