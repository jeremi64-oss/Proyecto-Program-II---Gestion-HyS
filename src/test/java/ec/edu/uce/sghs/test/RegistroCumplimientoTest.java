package ec.edu.uce.sghs.test;

import ec.edu.uce.sghs.dominio.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class RegistroCumplimientoTest {

    @Test
    void constructorSinArgumentosUsaValoresPorDefecto() {
        RegistroCumplimiento o = new RegistroCumplimiento();
        assertEquals(0L, o.getIdRegistro().longValue());
        assertFalse(o.isCumplido());
    }

    @Test
    void constructorConArgumentosAsignaLosValores() {
        RegistroCumplimiento o = Datos.registroCumplimiento(5L, "Ana");
        assertEquals(5L, o.getIdRegistro().longValue());
        assertTrue(o.isCumplido());
        assertEquals(LocalDate.of(2026, 1, 6), o.getFecha());
    }

    @Test
    void toStringMuestraLosAtributos() {
        String texto = Datos.registroCumplimiento(1L, "Ana").toString();
        assertTrue(texto.startsWith("RegistroCumplimiento{"));
        assertTrue(texto.contains("idRegistro=1"));
        assertTrue(texto.contains("fecha=2026-01-02"));
        assertTrue(texto.contains("cumplido=true"));
    }

    @Test
    void equalsYHashCode() {
        RegistroCumplimiento a = Datos.registroCumplimiento(1L, "Ana");
        RegistroCumplimiento igual = Datos.registroCumplimiento(1L, "Beto");
        RegistroCumplimiento distinto = Datos.registroCumplimiento(2L, "Ana");
        assertEquals(a, a);
        assertEquals(a, igual);
        assertEquals(a.hashCode(), igual.hashCode());
        assertNotEquals(a, distinto);
        assertNotEquals(a, null);
        assertNotEquals(a, "texto");
    }
}
