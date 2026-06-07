package org.example.ejer2;

import java.time.LocalDate;

public class Persona {
   private LocalDate fechaNac;
   private FechaStrategy formaFecha;

    public Persona(LocalDate fechaNac, FechaStrategy estrategia) {
        this.fechaNac = fechaNac;
        this.formaFecha = estrategia;
    }

    public void setFormaFecha(FechaStrategy formaFecha) {
        this.formaFecha = formaFecha;
    }

    public String fechaNacimiento() {
        if (this.formaFecha == null) {
            throw new IllegalStateException("No se ha definido una estrategia de formato de fecha.");
        }
        return this.formaFecha.formatear(this.fechaNac);
    }
}
