package com.darknesstcg.dao.criteria;

import com.darknesstcg.model.AbstractValueObject;

public class DireccionCriteria extends AbstractValueObject {

    private Long idUsuario;
    private Long idLocalidad;
    private Long idProvincia;

    public DireccionCriteria() {}

    // --- GETTERS Y SETTERS ---

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Long getIdLocalidad() {
        return idLocalidad;
    }

    public void setIdLocalidad(Long idLocalidad) {
        this.idLocalidad = idLocalidad;
    }

    public Long getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Long idProvincia) {
        this.idProvincia = idProvincia;
    }

}