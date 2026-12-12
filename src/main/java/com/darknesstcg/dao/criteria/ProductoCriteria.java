package com.darknesstcg.dao.criteria;

import com.darknesstcg.model.AbstractValueObject;
import java.math.BigDecimal;

public class ProductoCriteria extends AbstractValueObject {

    public static final String ORDER_BY_PRICE_ASC = "precio_asc";
    public static final String ORDER_BY_PRICE_DESC = "precio_desc";
    public static final String ORDER_BY_NAME_ASC = "nombre_asc";
    public static final String ORDER_BY_NEWEST = "recientes";

    private String juego;              // 'Pokémon TCG', 'One Piece Card Game', etc.
    private Long idCategoria;
    private Long idTipo;
    private Long idExpansion;
    private Long idRareza;
    private BigDecimal precioMin;
    private BigDecimal precioMax;
    private String nombre;      
    private String estadoConservacion;  // 'Near Mint', 'Sealed', etc.
    private Boolean soloEnStock;       // Si es true, ignora productos con stock = 0

    private String orden = ORDER_BY_NEWEST;

    public ProductoCriteria() {}

    // --- GETTERS Y SETTERS ---

    public String getJuego() {
        return juego;
    }

    public void setJuego(String juego) {
        this.juego = juego;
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
        if (orden == null) {
            this.orden = ORDER_BY_NEWEST;
        } else if (ORDER_BY_PRICE_ASC.equals(orden) || ORDER_BY_PRICE_DESC.equals(orden)
                || ORDER_BY_NAME_ASC.equals(orden) || ORDER_BY_NEWEST.equals(orden)) {
            this.orden = orden;
        } else {
            throw new IllegalArgumentException("La opción de ordenación no es válida.");
        }
    }

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
}