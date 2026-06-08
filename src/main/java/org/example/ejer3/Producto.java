package org.example.ejer3;

public class Producto {
    private double precio;
    private CalculadorDePreciosStrategy calcular;

    public Producto(double precio, CalculadorDePreciosStrategy calcular) {
        this.precio = precio;
        this.calcular = calcular;
    }

    public double getPrecio() {
        return precio;
    }

    public double precioFinal() {
        double total = calcular.calcularPrecioFinal(this);
        return total;
    }
}