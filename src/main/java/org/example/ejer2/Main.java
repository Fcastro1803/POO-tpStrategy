package org.example.ejer2;


import java.time.LocalDate;

public class Main {
    static void main() {
        Persona p = new Persona(LocalDate.of(1986, 6, 3), new CortaStrategy());
        System.out.println("Corta: " + p.fechaNacimiento()); // Imprime "3-06-1986"
        p.setFormaFecha(new LargaStrategy());
        System.out.println("Larga: " + p.fechaNacimiento()); // Imprime "3 de junio de 1986"
    }
}