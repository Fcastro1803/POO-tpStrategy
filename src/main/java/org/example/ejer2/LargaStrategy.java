package org.example.ejer2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class LargaStrategy implements FechaStrategy {
    @Override
    public String formatear(LocalDate fecha) {
        DateTimeFormatter formatoLargo = DateTimeFormatter.ofPattern("d 'de' MMMM 'de' yyyy", new Locale("es", "AR"));
        String resultado = fecha.format(formatoLargo);
        return resultado;
    }
}
