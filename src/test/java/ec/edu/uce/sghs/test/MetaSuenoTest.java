package ec.edu.uce.sghs.test;

import ec.edu.uce.sghs.dominio.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class MetaSuenoTest {

    @Test
    void constructorSinArgumentosUsaValoresPorDefecto() {
        MetaSueno o = new MetaSueno();
        assertEquals(0L, o.getIdMeta().longValue());
        assertNotNull(o.getFechaInicio());
        assertEquals(8.0, o.getHorasSuenoOptimas(), 0.001);
    }

    @Test
    void constructorConArgumentosAsignaLosValores() {
        MetaSueno o = Datos.metaSueno(5L, "Ana");
        assertEquals(5L, o.getIdMeta().longValue());
        assertEquals(LocalTime.of(22, 0), o.getHoraDormirObjetivo());
        assertTrue(o instanceof MetaSMART);
    }

    @Test
    void toStringMuestraLosAtributos() {
        String texto = Datos.metaSueno(1L, "Ana").toString();
        assertTrue(texto.startsWith("MetaSueno{"));
        assertTrue(texto.contains("idMeta=1"));
        assertTrue(texto.contains("descripcionEspecifica='Ana'"));
        assertTrue(texto.contains("horaDormirObjetivo=22:00"));
        assertTrue(texto.contains("horasSuenoOptimas=8.0"));
    }

    @Test
    void equalsYHashCode() {
        MetaSueno a = Datos.metaSueno(1L, "Ana");
        MetaSueno igual = Datos.metaSueno(1L, "Beto");
        MetaSueno distinto = Datos.metaSueno(2L, "Ana");
        assertEquals(a, a);
        assertEquals(a, igual);
        assertEquals(a.hashCode(), igual.hashCode());
        assertNotEquals(a, distinto);
        assertNotEquals(a, null);
        assertNotEquals(a, "texto");
    }

    @Test
    void configurarMetaConParametrosYConObjeto() {
        MetaSueno meta = new MetaSueno();
        meta.configurarMeta(LocalTime.of(23, 0), LocalTime.of(7, 0), 8.0);
        assertEquals(LocalTime.of(23, 0), meta.getHoraDormirObjetivo());
        MetaSueno datos = Datos.metaSueno(2L, "Beto");
        meta.configurarMeta(datos);
        assertEquals(LocalTime.of(22, 0), meta.getHoraDormirObjetivo());
        assertEquals(LocalTime.of(6, 0), meta.getHoraDespertarObjetivo());
    }
}
