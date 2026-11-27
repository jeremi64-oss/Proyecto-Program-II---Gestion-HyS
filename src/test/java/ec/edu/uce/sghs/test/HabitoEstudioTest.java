package ec.edu.uce.sghs.test;

import ec.edu.uce.sghs.dominio.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class HabitoEstudioTest {

    @Test
    void constructorSinArgumentosUsaValoresPorDefecto() {
        HabitoEstudio o = new HabitoEstudio();
        assertEquals(0L, o.getIdHabito().longValue());
        assertEquals("INCORPORAR", o.getPolaridad());
        assertTrue(o.isActivo());
        assertEquals(45, o.getMinutosPorSesion());
    }

    @Test
    void constructorConArgumentosAsignaLosValores() {
        HabitoEstudio o = Datos.estudio(5L, "Ana");
        assertEquals(5L, o.getIdHabito().longValue());
        assertEquals("Ana", o.getNombre());
        assertEquals(2, o.getDiasSemana().length);
        assertEquals("Java", o.getAsignatura());
        assertTrue(o instanceof Habito);
    }

    @Test
    void toStringMuestraLosAtributos() {
        String texto = Datos.estudio(1L, "Ana").toString();
        assertTrue(texto.startsWith("HabitoEstudio{"));
        assertTrue(texto.contains("idHabito=1"));
        assertTrue(texto.contains("nombre='Ana'"));
        assertTrue(texto.contains("polaridad='INCORPORAR'"));
        assertTrue(texto.contains("diasSemana=[LUNES, MIERCOLES]"));
        assertTrue(texto.contains("asignatura='Java'"));
        assertTrue(texto.contains("minutosPorSesion=45"));
        assertTrue(texto.contains("minutosDescanso=10"));
    }

    @Test
    void equalsYHashCode() {
        HabitoEstudio a = Datos.estudio(1L, "Ana");
        HabitoEstudio igual = Datos.estudio(1L, "Beto");
        HabitoEstudio distinto = Datos.estudio(2L, "Ana");
        assertEquals(a, a);
        assertEquals(a, igual);
        assertEquals(a.hashCode(), igual.hashCode());
        assertNotEquals(a, distinto);
        assertNotEquals(a, null);
        assertNotEquals(a, "texto");
    }

    @Test
    void configurarSesionConParametrosYConObjeto() {
        HabitoEstudio h = new HabitoEstudio();
        h.configurarSesion("Fisica", 50, 5);
        assertEquals("Fisica", h.getAsignatura());
        h.configurarSesion(Datos.estudio(2L, "Beto"));
        assertEquals("Java", h.getAsignatura());
        assertEquals(45, h.getMinutosPorSesion());
    }
}
