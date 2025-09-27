/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cinepunto5;
/**
 *
 * @author pc
 */
import java.util.*;

public class Sala {
    private final int numeroSala;
    private final List<Factura> facturas;

    public Sala(int numeroSala) {
        this.numeroSala = numeroSala;
        this.facturas = new ArrayList<>();
    }

    public void agregarFactura(Factura f) {
        facturas.add(f);
    }

    public double totalFacturadoPorPromotora(String promotora) {
        double total = 0;
        for (Factura f : facturas) {
            if (f.getPromotora().equals(promotora)) {
                total += f.calcularTotal();
            }
        }
        return total;
    }

    public String tipoFuncionMasVendida() {
        Map<String, Integer> conteo = new HashMap<>();
        for (Factura f : facturas) {
            conteo.put(f.getTipoFuncion(),
                       conteo.getOrDefault(f.getTipoFuncion(), 0) + f.getNumeroBoletas());
        }
        String masVendido = null;
        int max = 0;
        for (String tipo : conteo.keySet()) {
            if (conteo.get(tipo) > max) {
                masVendido = tipo;
                max = conteo.get(tipo);
            }
        }
        return masVendido;
    }

    public void mostrarFacturas() {
        facturas.forEach(f -> {
            System.out.println(f);
        });
    }
}
