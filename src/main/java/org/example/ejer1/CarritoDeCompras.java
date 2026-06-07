package org.example.ejer1;

import java.util.ArrayList;
import java.util.List;

public class CarritoDeCompras {
    private List<Producto> productos = new ArrayList<>();
    private FormaEnvioStrategy formaEnvio;

    public void setFormaEnvio(FormaEnvioStrategy formaEnvio) {
        this.formaEnvio = formaEnvio;
    }

    public void agregarProducto(Producto p) {
        this.productos.add(p);
    }

    private double calcularSubtotalProductos() {
        return productos.stream().mapToDouble(Producto::getPrecio).sum();
    }

    private double calcularPesoTotal() {
        return productos.stream().mapToDouble(Producto::getPesoKg).sum();
    }

    public double calcularCostoTotal(String destino, int distanciaKm) {
        if (this.formaEnvio == null) {
            throw new IllegalStateException("Debe seleccionar una forma de envío primero.");
        }

        double subtotal = calcularSubtotalProductos();
        double pesoTotal = calcularPesoTotal();

        //Aplicamos Polimorfismo para calcular el costo de envío según la estrategia seleccionada
        double costoEnvio = this.formaEnvio.calcularCostoEnvio(destino, pesoTotal, distanciaKm);

        System.out.println("Subtotal Productos: $" + subtotal);
        System.out.println("Costo de Envío: $" + costoEnvio);

        return subtotal + costoEnvio;
    }
}
