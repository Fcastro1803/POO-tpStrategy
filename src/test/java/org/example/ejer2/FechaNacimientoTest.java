package org.example.ejer2;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FechaNacimientoTest {

    @Test
    public void testCortaStrategy() {
        Persona p = new Persona(LocalDate.of(1986, 6, 3), new CortaStrategy());
        assertEquals("3-06-1986", p.fechaNacimiento());
    }

    @Test
    public void testLargaStrategy() {
        Persona p = new Persona(LocalDate.of(1986, 6, 3), new LargaStrategy());
        assertEquals("3 de junio de 1986", p.fechaNacimiento());
    }
}

