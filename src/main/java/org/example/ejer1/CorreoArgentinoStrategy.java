package org.example.ejer1;

public class CorreoArgentinoStrategy implements FormaEnvioStrategy {
    @Override
    public double calcularCostoEnvio(String destino, double pesoTotal, int distanciaKm) {
        if (destino.equalsIgnoreCase("Capital Federal")) {
            return 500; // Monto fijo único para Capital
        } else {
            // Fijo de 800 + $5 por cada kilómetro de distancia
            return 800 + (5 * distanciaKm);
        }
    }
}