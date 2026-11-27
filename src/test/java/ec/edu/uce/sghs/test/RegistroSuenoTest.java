package ec.edu.uce.sghs.test;

import ec.edu.uce.sghs.dominio.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class RegistroSuenoTest {

    @Test
    void constructorSinArgumentosUsaValoresPorDefecto() {
        RegistroSueno o = new RegistroSueno();
        assertEquals(0L, o.getIdRegistro().longValue());
        assertEquals(8.0, o.getHorasDormidas(), 0.001);
    }

    @Test
    void constructorConArgumentosAsignaLosValores() {
        RegistroSueno o = Datos.registroSueno(5L, "Ana");
        assertEquals(5L, o.getIdRegistro().longValue());
        assertEquals(LocalTime.of(6, 0), o.getHoraDespertar());
    }

    @Test
    void toStringMuestraLosAtributos() {
        String texto = Datos.registroSueno(1L, "Ana").toString();
        assertTrue(texto.startsWith("RegistroSueno{"));
        assertTrue(texto.contains("idRegistro=1"));
        assertTrue(texto.contains("horaAcostarse=22:00"));
        assertTrue(texto.contains("horaDespertar=06:00"));
        assertTrue(texto.contains("horasDormidas=8.0"));
    }

    @Test
    void equalsYHashCode() {
        RegistroSueno a = Datos.registroSueno(1L, "Ana");
        RegistroSueno igual = Datos.registroSueno(1L, "Beto");
        RegistroSueno distinto = Datos.registroSueno(2L, "Ana");
        assertEquals(a, a);
        assertEquals(a, igual);
        assertEquals(a.hashCode(), igual.hashCode());
        assertNotEquals(a, distinto);
        assertNotEquals(a, null);
        assertNotEquals(a, "texto");
    }

    @Test
    void calcularHorasCruzandoMedianoche() {
        assertEquals(8.0, RegistroSueno.calcularHoras(LocalTime.of(22, 0), LocalTime.of(6, 0)), 0.001);
        assertEquals(1.5, RegistroSueno.calcularHoras(LocalTime.of(1, 0), LocalTime.of(2, 30)), 0.001);
    }
}
