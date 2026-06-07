package org.example.ejer2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CortaStrategy implements FechaStrategy {
    @Override
    public String formatear(LocalDate fecha) {
        DateTimeFormatter formatoCorto = DateTimeFormatter.ofPattern("d-MM-yyyy");
        return fecha.format(formatoCorto); // Devuelve el String listo "3-06-1986"
    }
}
