
package com.mycompany.cinepunto5;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author pc
 */
public class Principal {
    public static void main(String[] args) {
        Cliente c1 = new Cliente("Daniel", true);
        Cliente c2 = new Cliente("Laura", false);

        Factura f1 = new Factura(c1, "Cine Colombia", "3D", 3);
        Factura f2 = new Factura(c2, "Royal Films", "35 mm", 5);

        Sala sala1 = new Sala(1);
        sala1.agregarFactura(f1);
        sala1.agregarFactura(f2);

        
        sala1.mostrarFacturas();

        
        System.out.println("\nTotal Cine Colombia: $" + sala1.totalFacturadoPorPromotora("Cine Colombia"));
        System.out.println("Total Royal Films: $" + sala1.totalFacturadoPorPromotora("Royal Films"));

        
        System.out.println("Tipo más vendido: " + sala1.tipoFuncionMasVendida());
    }
}

