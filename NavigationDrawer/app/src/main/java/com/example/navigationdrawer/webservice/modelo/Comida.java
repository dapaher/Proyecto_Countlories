package com.example.navigationdrawer.webservice.modelo;


import java.util.Date;

public class Comida {
    private int id;
    private int id_usuario;
    private String tipo;
    private Date fecha;

    public Comida(int id_usuario, String tipo, Date fecha) {
        this.id_usuario = id_usuario;
        this.tipo = tipo;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return id+"";
    }
}
