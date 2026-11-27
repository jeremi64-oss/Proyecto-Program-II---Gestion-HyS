package ec.edu.uce.sghs.test;

import ec.edu.uce.sghs.dominio.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class HabitoHigieneTest {

    @Test
    void constructorSinArgumentosUsaValoresPorDefecto() {
        HabitoHigiene o = new HabitoHigiene();
        assertEquals(0L, o.getIdHabito().longValue());
        assertEquals("INCORPORAR", o.getPolaridad());
        assertTrue(o.isActivo());
        assertEquals(1, o.getVecesAlDiaObjetivo());
    }

    @Test
    void constructorConArgumentosAsignaLosValores() {
        HabitoHigiene o = Datos.higiene(5L, "Ana");
        assertEquals(5L, o.getIdHabito().longValue());
        assertEquals("Ana", o.getNombre());
        assertEquals(2, o.getDiasSemana().length);
        assertEquals("Dientes", o.getZonaCuidado());
        assertTrue(o instanceof Habito);
    }

    @Test
    void toStringMuestraLosAtributos() {
        String texto = Datos.higiene(1L, "Ana").toString();
        assertTrue(texto.startsWith("HabitoHigiene{"));
        assertTrue(texto.contains("idHabito=1"));
        assertTrue(texto.contains("nombre='Ana'"));
        assertTrue(texto.contains("polaridad='INCORPORAR'"));
        assertTrue(texto.contains("diasSemana=[LUNES, MIERCOLES]"));
        assertTrue(texto.contains("zonaCuidado='Dientes'"));
        assertTrue(texto.contains("vecesAlDiaObjetivo=3"));
        assertTrue(texto.contains("duracionMinutos=5"));
    }

    @Test
    void equalsYHashCode() {
        HabitoHigiene a = Datos.higiene(1L, "Ana");
        HabitoHigiene igual = Datos.higiene(1L, "Beto");
        HabitoHigiene distinto = Datos.higiene(2L, "Ana");
        assertEquals(a, a);
        assertEquals(a, igual);
        assertEquals(a.hashCode(), igual.hashCode());
        assertNotEquals(a, distinto);
        assertNotEquals(a, null);
        assertNotEquals(a, "texto");
    }

    @Test
    void actualizarRutinaConParametrosYConObjeto() {
        HabitoHigiene h = new HabitoHigiene();
        h.actualizarRutina("Manos", 6, 2);
        assertEquals("Manos", h.getZonaCuidado());
        h.actualizarRutina(Datos.higiene(2L, "Beto"));
        assertEquals("Dientes", h.getZonaCuidado());
        assertEquals(3, h.getVecesAlDiaObjetivo());
    }
}
