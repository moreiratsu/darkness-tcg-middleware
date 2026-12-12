package com.darknesstcg.model.dto;

import java.math.BigDecimal;

import com.darknesstcg.model.AbstractValueObject;

public class ProductoCatalogoDTO extends AbstractValueObject{

    private int idProducto;
    private String nombre;            // De traduccion_producto
    private String descripcion;       // De traduccion_producto
    private String juego;             // 'Pokémon TCG', 'One Piece Card Game', etc.
    private String nombreCategoria;   // De categoria
    private String nombreExpansion;   // De expansion
    private String nombreRareza;      // De rareza
    private BigDecimal precio;
    private int stock;
    private String imagenUrl;
    private String estadoConservacion; // "Near Mint", "Gem Mint", "Sealed"

    // Único constructor vacío
    public ProductoCatalogoDTO() {}

    // --- GETTERS Y SETTERS ---

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getJuego() {
        return juego;
    }

    public void setJuego(String juego) {
        this.juego = juego;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }

    public String getNombreExpansion() {
        return nombreExpansion;
    }

    public void setNombreExpansion(String nombreExpansion) {
        this.nombreExpansion = nombreExpansion;
    }

    public String getNombreRareza() {
        return nombreRareza;
    }

    public void setNombreRareza(String nombreRareza) {
        this.nombreRareza = nombreRareza;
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

    public String getEstadoConservacion() {
        return estadoConservacion;
    }

    public void setEstadoConservacion(String estadoConservacion) {
        this.estadoConservacion = estadoConservacion;
    }

}