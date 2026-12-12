package com.darknesstcg.model;

import java.math.BigDecimal;

public class Producto extends AbstractValueObject{

    private int idProducto;
    private int idCategoria;
    private int idTipo;
    private Integer idExpansion; // Integer permite null si es un accesorio
    private Integer idRareza;    // Integer permite null
    private BigDecimal precio;
    private int stock;
    private String imagenUrl;
    private String juego;        // 'Pokémon TCG', 'One Piece Card Game', etc.
    private String estadoConservacion; // 'Near Mint', 'Gem Mint', 'Sealed'

    // Constructor vacío
    public Producto() {}

    // --- GETTERS Y SETTERS ---

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public int getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(int idTipo) {
        this.idTipo = idTipo;
    }

    public Integer getIdExpansion() {
        return idExpansion;
    }

    public void setIdExpansion(Integer idExpansion) {
        this.idExpansion = idExpansion;
    }

    public Integer getIdRareza() {
        return idRareza;
    }

    public void setIdRareza(Integer idRareza) {
        this.idRareza = idRareza;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public String getJuego() {
        return juego;
    }

    public void setJuego(String juego) {
        this.juego = juego;
    }

    public String getEstadoConservacion() {
        return estadoConservacion;
    }

    public void setEstadoConservacion(String estadoConservacion) {
        this.estadoConservacion = estadoConservacion;
    }
}