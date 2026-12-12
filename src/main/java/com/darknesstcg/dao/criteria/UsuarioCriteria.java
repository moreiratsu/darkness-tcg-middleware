package com.darknesstcg.dao.criteria;

import com.darknesstcg.model.AbstractValueObject;
import java.time.LocalDate;

public class UsuarioCriteria extends AbstractValueObject {

    private String textoBusqueda; // Busca por nombre, apellidos o email
    private Integer idRol;        // Filtrar por 'ADMIN' o 'CLIENTE'
    private Integer idGenero;
    private LocalDate fechaRegistroDesde;
    private LocalDate fechaRegistroHasta;

    private int pagina = 1;
    private int limite = 10;

    public UsuarioCriteria() {}

    public int getOffset() {
        return (pagina - 1) * limite;
    }

    // --- GETTERS Y SETTERS ---

    public String getTextoBusqueda() {
        return textoBusqueda;
    }

    public void setTextoBusqueda(String textoBusqueda) {
        this.textoBusqueda = textoBusqueda;
    }

    public Integer getIdRol() {
        return idRol;
    }

    public void setIdRol(Integer idRol) {
        this.idRol = idRol;
    }

    public Integer getIdGenero() {
        return idGenero;
    }

    public void setIdGenero(Integer idGenero) {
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