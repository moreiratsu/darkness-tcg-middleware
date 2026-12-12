package com.darknesstcg.dao.criteria;

import com.darknesstcg.model.AbstractValueObject;
import java.time.LocalDate;

public class UsuarioCriteria extends AbstractValueObject {

	public final String ORDER_BY_ID = " usuario.id_usuario ";
	public final String ORDER_BY_NAME = " usuario.nombre ";
	public final String ORDER_BY_REGISTER_DATE = "usuario.fecha_registro";
	
    private String nombre; 
    private String email;
    private String apellidos;
    private Long idRol;        // Filtrar por 'ADMIN' o 'CLIENTE'
    private Long idGenero;
    private LocalDate fechaRegistroDesde;
    private LocalDate fechaRegistroHasta;

    private String orderBy = ORDER_BY_REGISTER_DATE;
    private boolean ascending = true;
    
    public UsuarioCriteria() {}

    // --- GETTERS Y SETTERS ---

    public Long getIdRol() {
        return idRol;
    }

    public void setIdRol(Long idRol) {
        this.idRol = idRol;
    }

    public Long getIdGenero() {
        return idGenero;
    }

    public void setIdGenero(Long idGenero) {
        this.idGenero = idGenero;
    }

    public LocalDate getFechaRegistroDesde() {
        return fechaRegistroDesde;
    }

    public void setFechaRegistroDesde(LocalDate fechaRegistroDesde) {
        this.fechaRegistroDesde = fechaRegistroDesde;
    }

    public LocalDate getFechaRegistroHasta() {
        return fechaRegistroHasta;
    }

    public void setFechaRegistroHasta(LocalDate fechaRegistroHasta) {
        this.fechaRegistroHasta = fechaRegistroHasta;
    }

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getOrderBy() {
		return orderBy;
	}

	public void setOrderBy(String orderBy) {
		this.orderBy = orderBy;
	}

	public boolean isAscending() {
		return ascending;
	}

	public void setAscending(boolean ascending) {
		this.ascending = ascending;
	}
}