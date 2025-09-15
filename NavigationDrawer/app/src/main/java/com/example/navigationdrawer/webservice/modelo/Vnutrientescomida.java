package com.example.navigationdrawer.webservice.modelo;

import java.math.BigDecimal;

public class Vnutrientescomida {
    private int id_comida;
    private BigDecimal valor_calculado;
    private int id_nutriente;

    public int getId_comida() {
        return id_comida;
    }

    public BigDecimal getValor_calculado() {
        return valor_calculado;
    }

    public int getId_nutriente() {
        return id_nutriente;
    }
}
