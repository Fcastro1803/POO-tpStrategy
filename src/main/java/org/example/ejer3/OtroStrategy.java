package org.example.ejer3;

public class OtroStrategy implements CalculadorDePreciosStrategy {
    private double impuestos = 0.15;
    private double descuentos = 0;
    @Override
    public double calcularPrecioFinal(Producto producto) {
        double total = producto.getPrecio() * (1 + impuestos);
        if (producto.getPrecio() > 50) {
            this.descuentos = 0.05;
            total *= (1 - descuentos);
        }
        if (producto.getPrecio() > 200) {
            total -= 10;
        }
        return total;
    }
}

