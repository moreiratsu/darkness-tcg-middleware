package com.darknesstcg.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Pedido extends AbstractValueObject{
    private Long idPedido;
    private Long idUsuario;
    private Long idDireccionEnvio;
    private Long idMetodoPago;
    private Long idEstado;
    private LocalDateTime fechaPedido;
    private BigDecimal total;

    public Pedido() {}

    public Long getIdPedido() { return idPedido; }
    public void setIdPedido(Long idPedido) { this.idPedido = idPedido; }

    public Long getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }

    public Long getIdDireccionEnvio() { return idDireccionEnvio; }
    public void setIdDireccionEnvio(Long idDireccionEnvio) { this.idDireccionEnvio = idDireccionEnvio; }

    public Long getIdMetodoPago() { return idMetodoPago; }
    public void setIdMetodoPago(Long idMetodoPago) { this.idMetodoPago = idMetodoPago; }

    public Long getIdEstado() { return idEstado; }
    public void setIdEstado(Long idEstado) { this.idEstado = idEstado; }

    public LocalDateTime getFechaPedido() { return fechaPedido; }
    public void setFechaPedido(LocalDateTime fechaPedido) { this.fechaPedido = fechaPedido; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
}