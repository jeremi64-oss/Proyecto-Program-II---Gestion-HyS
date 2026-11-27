package ec.edu.uce.sghs.test;

import ec.edu.uce.sghs.dominio.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class HabitoAlimenticioTest {

    @Test
    void constructorSinArgumentosUsaValoresPorDefecto() {
        HabitoAlimenticio o = new HabitoAlimenticio();
        assertEquals(0L, o.getIdHabito().longValue());
        assertEquals("INCORPORAR", o.getPolaridad());
        assertTrue(o.isActivo());
        assertEquals(LocalTime.of(12, 0), o.getHoraComidaObjetivo());
    }

    @Test
    void constructorConArgumentosAsignaLosValores() {
        HabitoAlimenticio o = Datos.alimenticio(5L, "Ana");
        assertEquals(5L, o.getIdHabito().longValue());
        assertEquals("Ana", o.getNombre());
        assertEquals(2, o.getDiasSemana().length);
        assertEquals("Almuerzo", o.getTipoComida());
        assertTrue(o instanceof Habito);
    }

    @Test
    void toStringMuestraLosAtributos() {
        String texto = Datos.alimenticio(1L, "Ana").toString();
        assertTrue(texto.startsWith("HabitoAlimenticio{"));
        assertTrue(texto.contains("idHabito=1"));
        assertTrue(texto.contains("nombre='Ana'"));
        assertTrue(texto.contains("polaridad='INCORPORAR'"));
        assertTrue(texto.contains("diasSemana=[LUNES, MIERCOLES]"));
        assertTrue(texto.contains("tipoComida='Almuerzo'"));
        assertTrue(texto.contains("porcionesObjetivo=2"));
        assertTrue(texto.contains("horaComidaObjetivo=13:00"));
    }

    @Test
    void equalsYHashCode() {
        HabitoAlimenticio a = Datos.alimenticio(1L, "Ana");
        HabitoAlimenticio igual = Datos.alimenticio(1L, "Beto");
        HabitoAlimenticio distinto = Datos.alimenticio(2L, "Ana");
        assertEquals(a, a);
        assertEquals(a, igual);
        assertEquals(a.hashCode(), igual.hashCode());
        assertNotEquals(a, distinto);
        assertNotEquals(a, null);
        assertNotEquals(a, "texto");
    }

    @Test
    void configurarComidaConParametrosYConObjeto() {
        HabitoAlimenticio h = new HabitoAlimenticio();
        h.configurarComida("Cena", 1, LocalTime.of(19, 0));
        assertEquals("Cena", h.getTipoComida());
        h.configurarComida(Datos.alimenticio(2L, "Beto"));
        assertEquals("Almuerzo", h.getTipoComida());
        assertEquals(LocalTime.of(13, 0), h.getHoraComidaObjetivo());
    }
}
