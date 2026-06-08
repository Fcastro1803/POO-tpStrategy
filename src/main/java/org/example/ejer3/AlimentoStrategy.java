package org.example.ejer3;


public class AlimentoStrategy implements CalculadorDePreciosStrategy {
    private double impuestos = 0.05;
    private double descuentos = 0.0;

    @Override
    public double calcularPrecioFinal(Producto producto) {
        double total = producto.getPrecio() * (1 + impuestos);

        if (producto.getPrecio() > 100) {
            this.descuentos = 0.15;
            total *= (1 - descuentos);
        }
        if (producto.getPrecio() > 200) {
            total -=10;
        }
        return total;
    }
}

