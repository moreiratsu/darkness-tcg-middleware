package com.darknesstcg.dao.criteria;

import com.darknesstcg.model.AbstractValueObject;

public class ResenaCriteria extends AbstractValueObject {

    private Integer idProducto;  // Reseñas de una carta concreta
    private Integer idUsuario;   // Reseñas escritas por un usuario
    private Integer puntuacion;  // Filtrar por 5 estrellas, 1 estrella, etc.

    private int pagina = 1;
    private int limite = 5;

    public ResenaCriteria() {}

    public int getOffset() {
        return (pagina - 1) * limite;
    }

    // --- GETTERS Y SETTERS ---

    public Integer getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Integer idProducto) {
        this.idProducto = idProducto;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Integer getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(Integer puntuacion) {
        this.puntuacion = puntuacion;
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