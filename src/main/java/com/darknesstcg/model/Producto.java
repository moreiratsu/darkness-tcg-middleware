package com.darknesstcg.model;

import java.math.BigDecimal;

public class Producto extends AbstractValueObject{

    private Long idProducto;
    private Long idCategoria;
    private Long idTipo;
    private Long idExpansion; // Nullable for accessories
    private Long idRareza;    // Nullable
    private BigDecimal precio;
    private int stock;
    private String juego;        // 'Pokémon TCG', 'One Piece Card Game', etc.
    private String estadoConservacion; // 'Near Mint', 'Gem Mint', 'Sealed'

    // Constructor vacío
    public Producto() {}

    // --- GETTERS Y SETTERS ---

    public Long getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    public Long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
    }

    public Long getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(Long idTipo) {
        this.idTipo = idTipo;
    }

    public Long getIdExpansion() {
        return idExpansion;
    }

    public void setIdExpansion(Long idExpansion) {
        this.idExpansion = idExpansion;
    }

    public Long getIdRareza() {
        return idRareza;
    }

    public void setIdRareza(Long idRareza) {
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