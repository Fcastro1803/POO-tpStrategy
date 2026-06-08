package org.example.ejer3;

public class Main {
    static void main(String[] args) {
        var p1 = new Producto(30, new LibroStrategy());
        var p2 = new Producto(330, new MedicinaStrategy());
        var p3 = new Producto(130, new AlimentoStrategy());
        var p4 = new Producto(130, new OtroStrategy());
        System.out.println(p1.precioFinal());
        System.out.println(p2.precioFinal());
        System.out.println(p3.precioFinal());
        System.out.println(p4.precioFinal());
    }
}