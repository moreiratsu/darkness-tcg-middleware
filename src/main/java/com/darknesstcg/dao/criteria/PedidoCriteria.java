package com.darknesstcg.dao.criteria;

import com.darknesstcg.model.AbstractValueObject;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PedidoCriteria extends AbstractValueObject {

    public static final String ORDER_BY_DATE_DESC = "fecha_desc";
    public static final String ORDER_BY_TOTAL_DESC = "total_desc";

    private Long idUsuario;       // Para ver los pedidos de un cliente concreto
    private Long idEstado;        // 'PENDIENTE', 'ENVIADO', 'CANCELADO'
    private Long idMetodoPago;    // 'Tarjeta', 'PayPal', 'Bizum'
    private LocalDateTime fechaDesde;
    private LocalDateTime fechaHasta;
    private BigDecimal totalMinimo;
    private BigDecimal totalMaximo;

    private String orden = ORDER_BY_DATE_DESC;

    public PedidoCriteria() {}

    // --- GETTERS Y SETTERS ---

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Long getIdEstado() {
        return idEstado;
    }

    public void setIdEstado(Long idEstado) {
        this.idEstado = idEstado;
    }

    public Long getIdMetodoPago() {
        return idMetodoPago;
    }

    public void setIdMetodoPago(Long idMetodoPago) {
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
        if (orden == null) {
            this.orden = ORDER_BY_DATE_DESC;
        } else if (ORDER_BY_DATE_DESC.equals(orden) || ORDER_BY_TOTAL_DESC.equals(orden)) {
            this.orden = orden;
        } else {
            throw new IllegalArgumentException("La opción de ordenación no es válida.");
        }
    }
}