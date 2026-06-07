package org.example.ejer1;

// Clase básica para los artículos de informática
public class Producto {
    private String nombre;
    private double precio;
    private double pesoKg;

    public Producto(String nombre, double precio, double pesoKg) {
        this.nombre = nombre;
        this.precio = precio;
        this.pesoKg = pesoKg;
    }

    public double getPrecio() { return precio; }
    public double getPesoKg() { return pesoKg; }
}
