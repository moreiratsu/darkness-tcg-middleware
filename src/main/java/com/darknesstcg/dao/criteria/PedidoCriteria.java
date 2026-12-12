package com.darknesstcg.dao.criteria;

import com.darknesstcg.model.AbstractValueObject;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PedidoCriteria extends AbstractValueObject {

    private Integer idUsuario;       // Para ver los pedidos de un cliente concreto
    private Integer idEstado;        // 'PENDIENTE', 'ENVIADO', 'CANCELADO'
    private Integer idMetodoPago;    // 'Tarjeta', 'PayPal', 'Bizum'
    private LocalDateTime fechaDesde;
    private LocalDateTime fechaHasta;
    private BigDecimal totalMinimo;
    private BigDecimal totalMaximo;

    private String orden;            // "fecha_desc", "total_desc"
    private int pagina = 1;
    private int limite = 10;

    public PedidoCriteria() {}

    public int getOffset() {
        return (pagina - 1) * limite;
    }

    // --- GETTERS Y SETTERS ---

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Integer getIdEstado() {
        return idEstado;
    }

    public void setIdEstado(Integer idEstado) {
        this.idEstado = idEstado;
    }

    public Integer getIdMetodoPago() {
        return idMetodoPago;
    }

    public void setIdMetodoPago(Integer idMetodoPago) {
        this.idMetodoPago = idMetodoPago;
    }

    public LocalDateTime getFechaDesde() {
        return fechaDesde;
    }

    public void setFechaDesde(LocalDateTime fechaDesde) {
        this.fechaDesde = fechaDesde;
    }

    public LocalDateTime getFechaHasta() {
        return fechaHasta;
    }

    public void setFechaHasta(LocalDateTime fechaHasta) {
        this.fechaHasta = fechaHasta;
    }

    public BigDecimal getTotalMinimo() {
        return totalMinimo;
    }

    public void setTotalMinimo(BigDecimal totalMinimo) {
        this.totalMinimo = totalMinimo;
    }

    public BigDecimal getTotalMaximo() {
        return totalMaximo;
    }

    public void setTotalMaximo(BigDecimal totalMaximo) {
        this.totalMaximo = totalMaximo;
    }

    public String getOrden() {
        return orden;
    }

    public void setOrden(String orden) {
        this.orden = orden;
    }

    public int getPagina() {
        return pagina;
    }

    public void setPagina(int pagina) {
        if (pagina > 0) this.pagina = pagina;
    }

    public int getLimite() {
        return limite;
    }

    public void setLimite(int limite) {
        if (limite > 0) this.limite = limite;
    }
}