package com.example.navigationdrawer.webservice.modelo;

public class Comida_Alimento_Porcion {
    private int id_alimento;
    private int id_comida;
    private int id_porcion;
    private int cantidad;

    public Comida_Alimento_Porcion(int id_alimento, int id_comida, int id_porcion, int cantidad) {
        this.id_alimento = id_alimento;
        this.id_comida = id_comida;
        this.id_porcion = id_porcion;
        this.cantidad = cantidad;
    }

    public int getId_alimento() {
        return id_alimento;
    }

    public void setId_alimento(int id_alimento) {
        this.id_alimento = id_alimento;
    }

    public int getId_comida() {
        return id_comida;
    }

    public void setId_comida(int id_comida) {
        this.id_comida = id_comida;
    }

    public int getId_porcion() {
        return id_porcion;
    }

    public void setId_porcion(int id_porcion) {
        this.id_porcion = id_porcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "Comida_Alimento_Porcion{" +
                "id_alimento=" + id_alimento +
                ", id_comida=" + id_comida +
                ", id_porcion=" + id_porcion +
                ", cantidad=" + cantidad +
                '}';
    }
}
