package ec.edu.uce.sghs.test;

import ec.edu.uce.sghs.dominio.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class CatalogoHabitosTest {

    @Test
    void constructorSinArgumentosUsaValoresPorDefecto() {
        CatalogoHabitos o = new CatalogoHabitos();
        assertEquals(0L, o.getIdCatalogo().longValue());
        assertEquals("1.0", o.getVersion());
    }

    @Test
    void constructorConArgumentosAsignaLosValores() {
        CatalogoHabitos o = Datos.catalogo(5L, "Ana");
        assertEquals(5L, o.getIdCatalogo().longValue());
        assertEquals("Ana", o.getCategoria());
    }

    @Test
    void toStringMuestraLosAtributos() {
        String texto = Datos.catalogo(1L, "Ana").toString();
        assertTrue(texto.startsWith("CatalogoHabitos{"));
        assertTrue(texto.contains("idCatalogo=1"));
        assertTrue(texto.contains("categoria='Ana'"));
        assertTrue(texto.contains("version='1.0'"));
        assertTrue(texto.contains("totalPlantillas=0"));
    }

    @Test
    void equalsYHashCode() {
        CatalogoHabitos a = Datos.catalogo(1L, "Ana");
        CatalogoHabitos igual = Datos.catalogo(1L, "Beto");
        CatalogoHabitos distinto = Datos.catalogo(2L, "Ana");
        assertEquals(a, a);
        assertEquals(a, igual);
        assertEquals(a.hashCode(), igual.hashCode());
        assertNotEquals(a, distinto);
        assertNotEquals(a, null);
        assertNotEquals(a, "texto");
    }

    @Test
    void crudPlantilla() {
        CatalogoHabitos owner = new CatalogoHabitos();
        Habito a = Datos.estudio(1L, "Ana");
        Habito b = Datos.estudio(2L, "Beto");
        assertTrue(owner.agregarPlantilla(a));
        assertTrue(owner.agregarPlantilla(b));
        assertEquals(2, owner.getTotalPlantillas());
        assertEquals(2, owner.getPlantillas().length);
        assertFalse(owner.agregarPlantilla(Datos.estudio(1L, "Otro")));
        assertFalse(owner.agregarPlantilla(null));
        assertSame(a, owner.consultarPlantilla(1L));
        assertNull(owner.consultarPlantilla(99L));
        Habito cambio = Datos.estudio(1L, "Nuevo");
        assertTrue(owner.editarPlantilla(cambio));
        assertSame(cambio, owner.consultarPlantilla(1L));
        assertFalse(owner.editarPlantilla(Datos.estudio(99L, "Nada")));
        assertEquals(3L, owner.siguienteIdPlantilla());
        assertTrue(owner.eliminarPlantilla(1L));
        assertNull(owner.consultarPlantilla(1L));
        assertEquals(1, owner.getTotalPlantillas());
        assertTrue(owner.eliminarPlantilla(b));
        assertEquals(0, owner.getTotalPlantillas());
        assertFalse(owner.eliminarPlantilla(1L));
    }

    @Test
    void noPermitePlantillasConElMismoNombre() {
        CatalogoHabitos c = new CatalogoHabitos();
        assertTrue(c.agregarPlantilla(Datos.estudio(1L, "Ana")));
        assertFalse(c.agregarPlantilla(Datos.higiene(2L, "ana")));
    }

    @Test
    void listarPorTipoYPorPolaridad() {
        CatalogoHabitos c = new CatalogoHabitos();
        c.agregarPlantilla(Datos.estudio(1L, "Ana"));
        c.agregarPlantilla(Datos.higiene(2L, "Beto"));
        c.agregarPlantilla(Datos.recreativo(3L, "Carlos"));
        assertEquals(1, c.listarPorTipo("Estudio").length);
        assertEquals(1, c.listarPorTipo("recreativo").length);
        assertEquals(0, c.listarPorTipo("Alimenticio").length);
        assertEquals(2, c.listarPorPolaridad("INCORPORAR").length);
        assertEquals(1, c.listarPorPolaridad("EVITAR").length);
    }
}
