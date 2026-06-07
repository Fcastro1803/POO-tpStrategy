package org.example.ejer1;

public class ColectivosSurStrategy implements FormaEnvioStrategy {
    @Override
    public double calcularCostoEnvio(String destino, double pesoTotal, int distanciaKm) {
        double costoBase = 0;

        // 1. Validar Destino
        if (destino.equalsIgnoreCase("Capital Federal")) {
            costoBase = 1000;
        } else if (destino.equalsIgnoreCase("Gran Buenos Aires")) {
            costoBase = 1500;
        } else {
            costoBase = 3000;
        }

        // 2. Validar Peso Adicional
        double adicionalPeso = 0;
        if (pesoTotal > 5 && pesoTotal <= 30) {
            adicionalPeso = 500;
        } else if (pesoTotal > 30) {
            adicionalPeso = 2000;
        }

        return costoBase + adicionalPeso;
    }
}
