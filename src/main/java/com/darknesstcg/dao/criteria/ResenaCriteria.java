package com.darknesstcg.dao.criteria;

import com.darknesstcg.model.AbstractValueObject;

public class ResenaCriteria extends AbstractValueObject {
	
	private final String ORDER_BY_NEWEST = "resena.fecha_resena DESC";
	private final String ORDER_BY_HIGHEST_RATED = "resena.puntuacion DESC";
	
    private Long idProducto;  // Reseñas de una carta concreta
    private Long idUsuario;   // Reseñas escritas por un usuario

    private String orderBy = ORDER_BY_NEWEST;
    
    public ResenaCriteria() {}


    // --- GETTERS Y SETTERS ---

    public Long getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }


	public String getORDER_BY_HIGHEST_RATED() {
		return ORDER_BY_HIGHEST_RATED;
	}


	public String getOrderBy() {
		return orderBy;
	}


	public void setOrderBy(String orderBy) {
		this.orderBy = orderBy;
	}

}