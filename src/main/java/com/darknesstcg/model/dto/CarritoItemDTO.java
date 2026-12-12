package com.darknesstcg.model.dto;

import java.math.BigDecimal;

import com.darknesstcg.model.AbstractValueObject;

public class CarritoItemDTO extends AbstractValueObject{

    private Long idCarrito;
    private Long idProducto;
    private String nombreProducto;   // Traducido
    private String juego;            // 'Pokémon TCG', 'One Piece', etc.
    private BigDecimal precioUnitario;
    private int cantidad;
    private int stockDisponible;

    // Único constructor vacío
    public CarritoItemDTO() {}


    // --- GETTERS Y SETTERS ---

    public Long getIdCarrito() {
        return idCarrito;
    }

    public void setIdCarrito(Long idCarrito) {
        this.idCarrito = idCarrito;
    }

    public Long getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public String getJuego() {
        return juego;
    }

    public void setJuego(String juego) {
        this.juego = juego;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getStockDisponible() {
        return stockDisponible;
    }

    public void setStockDisponible(int stockDisponible) {
        this.stockDisponible = stockDisponible;
    }

}