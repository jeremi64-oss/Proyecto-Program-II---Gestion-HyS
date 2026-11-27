package ec.edu.uce.sghs.test;

import ec.edu.uce.sghs.dominio.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class MetaSMARTTest {

    @Test
    void constructorSinArgumentosUsaValoresPorDefecto() {
        MetaSMART o = new MetaSMART();
        assertEquals(0L, o.getIdMeta().longValue());
        assertEquals("", o.getDescripcionEspecifica());
        assertEquals(0.0, o.getValorMedible(), 0.001);
    }

    @Test
    void constructorConArgumentosAsignaLosValores() {
        MetaSMART o = Datos.metaSmart(5L, "Ana");
        assertEquals(5L, o.getIdMeta().longValue());
        assertEquals("Ana", o.getDescripcionEspecifica());
        assertEquals("horas", o.getUnidadMedida());
    }

    @Test
    void toStringMuestraLosAtributos() {
        String texto = Datos.metaSmart(1L, "Ana").toString();
        assertTrue(texto.startsWith("MetaSMART{"));
        assertTrue(texto.contains("idMeta=1"));
        assertTrue(texto.contains("descripcionEspecifica='Ana'"));
        assertTrue(texto.contains("valorMedible=8.0"));
        assertTrue(texto.contains("unidadMedida='horas'"));
        assertTrue(texto.contains("fechaFin=2026-01-31"));
    }

    @Test
    void equalsYHashCode() {
        MetaSMART a = Datos.metaSmart(1L, "Ana");
        MetaSMART igual = Datos.metaSmart(1L, "Beto");
        MetaSMART distinto = Datos.metaSmart(2L, "Ana");
        assertEquals(a, a);
        assertEquals(a, igual);
        assertEquals(a.hashCode(), igual.hashCode());
        assertNotEquals(a, distinto);
        assertNotEquals(a, null);
        assertNotEquals(a, "texto");
    }
}
