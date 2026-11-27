package ec.edu.uce.sghs.test;

import ec.edu.uce.sghs.dominio.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class MetaHabitoTest {

    @Test
    void constructorSinArgumentosUsaValoresPorDefecto() {
        MetaHabito o = new MetaHabito();
        assertEquals(0L, o.getIdMeta().longValue());
        assertNotNull(o.getFechaInicio());
        assertEquals(1, o.getFrecuenciaSemanal());
    }

    @Test
    void constructorConArgumentosAsignaLosValores() {
        MetaHabito o = Datos.metaHabito(5L, "Ana");
        assertEquals(5L, o.getIdMeta().longValue());
        assertEquals(5, o.getFrecuenciaSemanal());
        assertTrue(o instanceof MetaSMART);
    }

    @Test
    void toStringMuestraLosAtributos() {
        String texto = Datos.metaHabito(1L, "Ana").toString();
        assertTrue(texto.startsWith("MetaHabito{"));
        assertTrue(texto.contains("idMeta=1"));
        assertTrue(texto.contains("descripcionEspecifica='Ana'"));
        assertTrue(texto.contains("frecuenciaSemanal=5"));
        assertTrue(texto.contains("rachaMinimaObjetivo=3"));
    }

    @Test
    void equalsYHashCode() {
        MetaHabito a = Datos.metaHabito(1L, "Ana");
        MetaHabito igual = Datos.metaHabito(1L, "Beto");
        MetaHabito distinto = Datos.metaHabito(2L, "Ana");
        assertEquals(a, a);
        assertEquals(a, igual);
        assertEquals(a.hashCode(), igual.hashCode());
        assertNotEquals(a, distinto);
        assertNotEquals(a, null);
        assertNotEquals(a, "texto");
    }

    @Test
    void configurarMetaConParametrosYConObjeto() {
        MetaHabito meta = new MetaHabito();
        meta.configurarMeta(4, 2);
        assertEquals(4, meta.getFrecuenciaSemanal());
        meta.configurarMeta(Datos.metaHabito(2L, "Beto"));
        assertEquals(5, meta.getFrecuenciaSemanal());
        assertEquals(3, meta.getRachaMinimaObjetivo());
    }

    @Test
    void metasDeDistintoTipoNoSonIguales() {
        assertNotEquals(Datos.metaHabito(1L, "Ana"), Datos.metaSueno(1L, "Ana"));
    }
}
