package org.example.ejer1;

public class Main {
    static void main() {
        //Creamos carrito y agregamos productos
        CarritoDeCompras carrito = new CarritoDeCompras();
        carrito.agregarProducto(new Producto("Monitor 24' Samsung", 150000, 4.5));
        carrito.agregarProducto(new Producto("Gabinete PC con Fuente", 90000, 6.0));
        // Peso total = 10.5 kg (Supera los 5kg)

        // El cliente vive en Viedma (asumamos 900 km de distancia a Capital)
        String destino = "Viedma";
        int distanciaKm = 900;

        System.out.println("=== COTIZANDO CON COLECTIVOS SUR ===");
        // Seteamos la primera estrategia
        carrito.setFormaEnvio(new ColectivosSurStrategy());
        double totalSur = carrito.calcularCostoTotal(destino, distanciaKm);
        System.out.println("TOTAL FINAL: $" + totalSur);

        System.out.println("\n=== COTIZANDO CON CORREO ARGENTINO ===");
        // Cambiamos la estrategia EN CALIENTE sobre el mismo carrito
        carrito.setFormaEnvio(new CorreoArgentinoStrategy());
        double totalCorreo = carrito.calcularCostoTotal(destino, distanciaKm);
        System.out.println("TOTAL FINAL: $" + totalCorreo);
    }
}
