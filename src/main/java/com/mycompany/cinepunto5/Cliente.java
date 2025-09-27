/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cinepunto5;

/**
 *
 * @author pc
 */
public class Cliente {
    private final String nombre;
    private final boolean tieneTarjeta;

    public Cliente(String nombre, boolean tieneTarjeta) {
        this.nombre = nombre;
        this.tieneTarjeta = tieneTarjeta;
    }

    public String getNombre() { return nombre; }
    public boolean getTieneTarjeta() { return tieneTarjeta; }

    @Override
    public String toString() {
        return "Cliente: " + nombre + " | Tarjeta descuento: " + (tieneTarjeta ? "Sí" : "No");
    }
}
