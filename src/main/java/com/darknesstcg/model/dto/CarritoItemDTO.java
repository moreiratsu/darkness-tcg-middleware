package com.darknesstcg.model.dto;

import java.math.BigDecimal;

import com.darknesstcg.model.AbstractValueObject;

public class CarritoItemDTO extends AbstractValueObject{

    private int idCarrito;
    private int idProducto;
    private String nombreProducto;   // Traducido
    private String juego;            // 'Pokémon TCG', 'One Piece', etc.
    private String imagenUrl;
    private BigDecimal precioUnitario;
    private int cantidad;
    private int stockDisponible;

    // Único constructor vacío
    public CarritoItemDTO() {}

    /**
     * Calcula automáticamente el subtotal de esta línea (precioUnitario * cantidad).
     */
    public BigDecimal getSubtotal() {
        if (precioUnitario != null && cantidad > 0) {
            return precioUnitario.multiply(BigDecimal.valueOf(cantidad));
        }
        return BigDecimal.ZERO;
    }

    // --- GETTERS Y SETTERS ---

    public int getIdCarrito() {
        return idCarrito;
    }

    public void setIdCarrito(int idCarrito) {
        this.idCarrito = idCarrito;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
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

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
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