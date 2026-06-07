package org.example;

public interface FormaEnvioStrategy {
    double calcularCostoEnvio(String destino, double pesoTotal, int distanciaKm);
}
