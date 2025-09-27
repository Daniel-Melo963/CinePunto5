/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cinepunto5;

/**
 *
 * @author pc
 */
public class Factura {
    private final Cliente cliente;
    private final String promotora;
    private final String tipoFuncion;
    private final int numeroBoletas;
    private final double valorUnitario;

    public Factura(Cliente cliente, String promotora, String tipoFuncion, int numeroBoletas) {
        this.cliente = cliente;
        this.promotora = promotora;
        this.tipoFuncion = tipoFuncion;
        this.numeroBoletas = numeroBoletas;
        this.valorUnitario = asignarValor(promotora, tipoFuncion);
    }

    private double asignarValor(String promotora, String tipoFuncion) {
        if (promotora.equals("Cine Colombia")) {
            if (tipoFuncion.equals("35 mm")) return 8000;
            else return 9500;
        } else if (promotora.equals("Royal Films")) {
            if (tipoFuncion.equals("35 mm")) return 6500;
            else return 8500;
        }
        return 0;
    }

    public double calcularTotal() {
        double total = numeroBoletas * valorUnitario;
        if (cliente.getTieneTarjeta()) {
            total *= 0.9; // descuento 10%
        }
        return total;
    }

    public String getPromotora() { return promotora; }
    public String getTipoFuncion() { return tipoFuncion; }
    public int getNumeroBoletas() { return numeroBoletas; }

    
    @Override
    public String toString() {
        return cliente + " | Promotora: " + promotora + " | Tipo: " + tipoFuncion +
                " | Boletas: " + numeroBoletas + " | Total: $" + calcularTotal();
    }
}

