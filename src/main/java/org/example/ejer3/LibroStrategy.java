package org.example.ejer3;

public class LibroStrategy implements CalculadorDePreciosStrategy{
    private double impuestos = 0.1;
    private double descuentos = 0.1;

    @Override
    public double calcularPrecioFinal(Producto producto) {
        double total = producto.getPrecio() * (1 + impuestos) * (1 - descuentos);
        if (producto.getPrecio() > 100) {
            total -= 10;
        }
        return total;

    }

}


