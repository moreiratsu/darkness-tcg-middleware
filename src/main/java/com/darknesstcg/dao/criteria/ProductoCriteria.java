package com.darknesstcg.dao.criteria;

import com.darknesstcg.model.AbstractValueObject;
import java.math.BigDecimal;

public class ProductoCriteria extends AbstractValueObject {

    private String juego;              // 'Pokémon TCG', 'One Piece Card Game', etc.
    private Integer idCategoria;
    private Integer idTipo;
    private Integer idExpansion;
    private Integer idRareza;
    private BigDecimal precioMin;
    private BigDecimal precioMax;
    private String textoBusqueda;      // Búsqueda por nombre de carta / descripción
    private String estadoConservacion;  // 'Near Mint', 'Sealed', etc.
    private Boolean soloEnStock;       // Si es true, ignora productos con stock = 0

    // Parámetros de ordenación y paginación
    private String orden;              // "precio_asc", "precio_desc", "nombre_asc", "recientes"
    private int pagina = 1;
    private int limite = 12;

    public ProductoCriteria() {}

    public int getOffset() {
        return (pagina - 1) * limite;
    }

    // --- GETTERS Y SETTERS ---

    public String getJuego() {
        return juego;
    }

    public void setJuego(String juego) {
        this.juego = juego;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public Integer getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(Integer idTipo) {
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

    public BigDecimal getPrecioMin() {
        return precioMin;
    }

    public void setPrecioMin(BigDecimal precioMin) {
        this.precioMin = precioMin;
    }

    public BigDecimal getPrecioMax() {
        return precioMax;
    }

    public void setPrecioMax(BigDecimal precioMax) {
        this.precioMax = precioMax;
    }

    public String getTextoBusqueda() {
        return textoBusqueda;
    }

    public void setTextoBusqueda(String textoBusqueda) {
        this.textoBusqueda = textoBusqueda;
    }

    public String getEstadoConservacion() {
        return estadoConservacion;
    }

    public void setEstadoConservacion(String estadoConservacion) {
        this.estadoConservacion = estadoConservacion;
    }

    public Boolean getSoloEnStock() {
        return soloEnStock;
    }

    public void setSoloEnStock(Boolean soloEnStock) {
        this.soloEnStock = soloEnStock;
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