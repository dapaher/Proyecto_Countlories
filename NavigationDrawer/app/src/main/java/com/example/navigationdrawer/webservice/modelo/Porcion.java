package com.example.navigationdrawer.webservice.modelo;

public class Porcion {
    private int id;
    private int id_unidades;
    private String nombre;
    private int cantidad;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_unidades() {
        return id_unidades;
    }

    public void setId_unidades(int id_unidades) {
        this.id_unidades = id_unidades;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        if (id_unidades==1){
            return nombre+" ("+cantidad+" g)";
        } else if (id_unidades==2) {
            return nombre+" ("+cantidad+" ml)";
        }
        else return "Porcion{" +
                "id=" + id +
                ", id_unidades=" + id_unidades +
                ", nombre='" + nombre + '\'' +
                ", cantidad=" + cantidad +
                '}';
    }
}
