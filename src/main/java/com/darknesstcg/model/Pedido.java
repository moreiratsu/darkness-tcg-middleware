package com.darknesstcg.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Pedido extends AbstractValueObject{
    private int idPedido;
    private int idUsuario;
    private int idDireccionEnvio;
    private int idMetodoPago;
    private int idEstado;
    private LocalDateTime fechaPedido;
    private BigDecimal total;

    public Pedido() {}

    public int getIdPedido() { return idPedido; }
    public void setIdPedido(int idPedido) { this.idPedido = idPedido; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public int getIdDireccionEnvio() { return idDireccionEnvio; }
    public void setIdDireccionEnvio(int idDireccionEnvio) { this.idDireccionEnvio = idDireccionEnvio; }

    public int getIdMetodoPago() { return idMetodoPago; }
    public void setIdMetodoPago(int idMetodoPago) { this.idMetodoPago = idMetodoPago; }

    public int getIdEstado() { return idEstado; }
    public void setIdEstado(int idEstado) { this.idEstado = idEstado; }

    public LocalDateTime getFechaPedido() { return fechaPedido; }
    public void setFechaPedido(LocalDateTime fechaPedido) { this.fechaPedido = fechaPedido; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
}