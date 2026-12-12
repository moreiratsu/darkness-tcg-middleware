package com.darknesstcg.model;

public class Categoria extends AbstractValueObject{

    private Long idCategoria;
    private String nombre;
    private String descripcion;

    // Constructor vacío
    public Categoria() {}

    // --- GETTERS Y SETTERS ---

    public Long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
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
}