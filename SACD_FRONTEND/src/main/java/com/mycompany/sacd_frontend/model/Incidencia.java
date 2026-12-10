package com.mycompany.sacd_frontend.model;

public class Incidencia {

    private Long id;
    private String titulo;
    private String descripcion;
    private String ubicacion;
    private String prioridad;
    private String estado;
    private String nodo_origen;
    private String fecha_creacion;

    public Incidencia() {
    }

    public Incidencia(
            String titulo,
            String descripcion,
            String ubicacion,
            String prioridad,
            String nodo_origen) {

        this.titulo = titulo;
        this.descripcion = descripcion;
        this.ubicacion = ubicacion;
        this.prioridad = prioridad;
        this.nodo_origen = nodo_origen;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNodo_origen() {
        return nodo_origen;
    }

    public void setNodo_origen(String nodo_origen) {
        this.nodo_origen = nodo_origen;
    }

    public String getFecha_creacion() {
        return fecha_creacion;
    }

    public void setFecha_creacion(String fecha_creacion) {
        this.fecha_creacion = fecha_creacion;
    }
}