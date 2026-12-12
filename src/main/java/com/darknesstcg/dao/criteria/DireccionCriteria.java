package com.darknesstcg.dao.criteria;

import com.darknesstcg.model.AbstractValueObject;

public class DireccionCriteria extends AbstractValueObject {

    private Integer idUsuario;
    private Integer idLocalidad;
    private Integer idProvincia;
    private Boolean soloPrincipal; // Si es true, recupera la dirección predeterminada

    public DireccionCriteria() {}

    // --- GETTERS Y SETTERS ---

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Integer getIdLocalidad() {
        return idLocalidad;
    }

    public void setIdLocalidad(Integer idLocalidad) {
        this.idLocalidad = idLocalidad;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Boolean getSoloPrincipal() {
        return soloPrincipal;
    }

    public void setSoloPrincipal(Boolean soloPrincipal) {
        this.soloPrincipal = soloPrincipal;
    }
}