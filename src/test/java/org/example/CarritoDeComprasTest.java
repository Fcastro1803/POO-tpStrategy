package org.example;

import org.example.ejer1.CarritoDeCompras;
import org.example.ejer1.ColectivosSurStrategy;
import org.example.ejer1.CorreoArgentinoStrategy;
import org.example.ejer1.Producto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CarritoDeComprasTest {

    @Test
    public void testCorreoArgentino_CapitalFederal_Fijo500() {
        CarritoDeCompras carrito = new CarritoDeCompras();
        carrito.agregarProducto(new Producto("Teclado", 2000, 0.8));
        carrito.agregarProducto(new Producto("Mouse", 1000, 0.2));

        carrito.setFormaEnvio(new CorreoArgentinoStrategy());
        double total = carrito.calcularCostoTotal("Capital Federal", 10);

        // Subtotal = 3000, envio fijo = 500 => total esperado = 3500
        assertEquals(3500.0, total, 0.0001);
    }

    @Test
    public void testColectivosSur_GranBuenosAires_PesoAdicional500() {
        CarritoDeCompras carrito = new CarritoDeCompras();
        // Crear productos para que el peso total sea >5 y <=30
        carrito.agregarProducto(new Producto("Monitor", 150000, 4.5));
        carrito.agregarProducto(new Producto("Gabinete", 90000, 6.0));

        carrito.setFormaEnvio(new ColectivosSurStrategy());
        double total = carrito.calcularCostoTotal("Gran Buenos Aires", 50);

        // Subtotal = 240000, base GBA = 1500, adicional por peso = 500 => total esperado = 242000
        assertEquals(242000.0, total, 0.0001);
    }
}

