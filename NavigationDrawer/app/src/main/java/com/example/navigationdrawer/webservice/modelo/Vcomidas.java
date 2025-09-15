package com.example.navigationdrawer.webservice.modelo;

public class Vcomidas {
    private int id_alimento;
    private int id_comida;
    private int id_porcion;
    private int cantidad;
    private String nombre;
    private String porcion;
    private int cantidad_porcion;
    private int id_unidad;

    public int getId_alimento() {
        return id_alimento;
    }

    public int getId_comida() {
        return id_comida;
    }

    public int getId_porcion() {
        return id_porcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPorcion() {
        return porcion;
    }

    public int getCantidad_porcion() {
        return cantidad_porcion;
    }

    @Override
    public String toString() {
        if (id_unidad==1){
            return nombre+";  "+cantidad+" "+porcion+" ("+cantidad_porcion*cantidad+" g)";
        } else if (id_unidad==2) {
            return nombre+";  "+cantidad+" "+porcion+" ("+cantidad_porcion*cantidad+" ml)";
        }
        return "";
    }
}
