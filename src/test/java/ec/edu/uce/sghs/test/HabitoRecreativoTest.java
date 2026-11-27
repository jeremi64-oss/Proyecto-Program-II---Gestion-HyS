package ec.edu.uce.sghs.test;

import ec.edu.uce.sghs.dominio.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class HabitoRecreativoTest {

    @Test
    void constructorSinArgumentosUsaValoresPorDefecto() {
        HabitoRecreativo o = new HabitoRecreativo();
        assertEquals(0L, o.getIdHabito().longValue());
        assertEquals("INCORPORAR", o.getPolaridad());
        assertTrue(o.isActivo());
        assertFalse(o.isRequiereCompania());
    }

    @Test
    void constructorConArgumentosAsignaLosValores() {
        HabitoRecreativo o = Datos.recreativo(5L, "Ana");
        assertEquals(5L, o.getIdHabito().longValue());
        assertEquals("Ana", o.getNombre());
        assertEquals(2, o.getDiasSemana().length);
        assertEquals("Futbol", o.getTipoActividad());
        assertTrue(o instanceof Habito);
    }

    @Test
    void toStringMuestraLosAtributos() {
        String texto = Datos.recreativo(1L, "Ana").toString();
        assertTrue(texto.startsWith("HabitoRecreativo{"));
        assertTrue(texto.contains("idHabito=1"));
        assertTrue(texto.contains("nombre='Ana'"));
        assertTrue(texto.contains("polaridad='EVITAR'"));
        assertTrue(texto.contains("diasSemana=[LUNES, MIERCOLES]"));
        assertTrue(texto.contains("tipoActividad='Futbol'"));
        assertTrue(texto.contains("duracionObjetivoMinutos=60"));
        assertTrue(texto.contains("requiereCompania=true"));
    }

    @Test
    void equalsYHashCode() {
        HabitoRecreativo a = Datos.recreativo(1L, "Ana");
        HabitoRecreativo igual = Datos.recreativo(1L, "Beto");
        HabitoRecreativo distinto = Datos.recreativo(2L, "Ana");
        assertEquals(a, a);
        assertEquals(a, igual);
        assertEquals(a.hashCode(), igual.hashCode());
        assertNotEquals(a, distinto);
        assertNotEquals(a, null);
        assertNotEquals(a, "texto");
    }

    @Test
    void configurarActividadConParametrosYConObjeto() {
        HabitoRecreativo h = new HabitoRecreativo();
        h.configurarActividad("Cine", 90, true);
        assertEquals("Cine", h.getTipoActividad());
        h.configurarActividad(Datos.recreativo(2L, "Beto"));
        assertEquals("Futbol", h.getTipoActividad());
        assertEquals(60, h.getDuracionObjetivoMinutos());
    }
}
