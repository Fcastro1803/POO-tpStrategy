package org.example.ejer1;

public interface FormaEnvioStrategy {
    double calcularCostoEnvio(String destino, double pesoTotal, int distanciaKm);
}
