package ec.edu.uce.sghs.test;

import ec.edu.uce.sghs.dominio.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class RutinaSuenoTest {

    @Test
    void constructorSinArgumentosUsaValoresPorDefecto() {
        RutinaSueno o = new RutinaSueno();
        assertEquals(0L, o.getIdRutina().longValue());
        assertTrue(o.isDespertarDiaSiguiente());
        assertNull(o.getMetaSueno());
    }

    @Test
    void constructorConArgumentosAsignaLosValores() {
        RutinaSueno o = Datos.rutina(5L, "Ana");
        assertEquals(5L, o.getIdRutina().longValue());
        assertEquals("Ana", o.getNombre());
        assertEquals(2, o.getDiasInicio().length);
    }

    @Test
    void toStringMuestraLosAtributos() {
        String texto = Datos.rutina(1L, "Ana").toString();
        assertTrue(texto.startsWith("RutinaSueno{"));
        assertTrue(texto.contains("idRutina=1"));
        assertTrue(texto.contains("nombre='Ana'"));
        assertTrue(texto.contains("diasInicio=[LUNES, MIERCOLES]"));
        assertTrue(texto.contains("horaAcostarse=22:00"));
        assertTrue(texto.contains("duracionHoras=8.0"));
    }

    @Test
    void equalsYHashCode() {
        RutinaSueno a = Datos.rutina(1L, "Ana");
        RutinaSueno igual = Datos.rutina(1L, "Beto");
        RutinaSueno distinto = Datos.rutina(2L, "Ana");
        assertEquals(a, a);
        assertEquals(a, igual);
        assertEquals(a.hashCode(), igual.hashCode());
        assertNotEquals(a, distinto);
        assertNotEquals(a, null);
        assertNotEquals(a, "texto");
    }

    @Test
    void editarRutinaConParametrosYConObjeto() {
        RutinaSueno r = Datos.rutina(1L, "Ana");
        r.editarRutina("Beto", LocalTime.of(23, 0), LocalTime.of(7, 0));
        assertEquals("Beto", r.getNombre());
        assertEquals(LocalTime.of(23, 0), r.getHoraAcostarse());
        r.editarRutina(Datos.rutina(2L, "Carlos"));
        assertEquals("Carlos", r.getNombre());
        assertEquals(LocalTime.of(22, 0), r.getHoraAcostarse());
    }
}
