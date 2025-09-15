package com.example.navigationdrawer.webservice.modelo;

import java.math.BigDecimal;

public class Alimento_Nutriente {
    private int id_alimento;
    private int id_nutriente;
    private BigDecimal valor;

    public Alimento_Nutriente(int id_alimento, int id_nutriente, BigDecimal valor) {
        this.id_alimento = id_alimento;
        this.id_nutriente = id_nutriente;
        this.valor = valor;
    }

    public int getId_alimento() {
        return id_alimento;
    }

    public void setId_alimento(int id_alimento) {
        this.id_alimento = id_alimento;
    }

    public int getId_nutriente() {
        return id_nutriente;
    }

    public void setId_nutriente(int id_nutriente) {
        this.id_nutriente = id_nutriente;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Alimento_Nutriente{" +
                "id_alimento=" + id_alimento +
                ", id_nutriente=" + id_nutriente +
                ", valor=" + valor +
                '}';
    }
}
