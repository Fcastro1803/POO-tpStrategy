package org.example.ejer3;

public class MedicinaStrategy implements CalculadorDePreciosStrategy {
    private double impuestos = 0;
    private double descuentos = 0;
    @Override
    public double calcularPrecioFinal(Producto producto) {
        double total = producto.getPrecio() * (1 + impuestos);
        if (producto.getPrecio() > 50) {
            this.descuentos = 0.1;
            total *= (1 - descuentos);
        }
        if (producto.getPrecio() > 100) {
            total -= 10;
        }
        return total;
    }
}

