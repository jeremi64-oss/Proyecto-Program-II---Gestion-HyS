package ec.edu.uce.sghs.test;

import ec.edu.uce.sghs.dominio.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class HabitoTest {

    @Test
    void constructorSinArgumentosUsaValoresPorDefecto() {
        Habito o = new Habito();
        assertEquals(0L, o.getIdHabito().longValue());
        assertEquals("INCORPORAR", o.getPolaridad());
        assertTrue(o.isActivo());
    }

    @Test
    void constructorConArgumentosAsignaLosValores() {
        Habito o = Datos.habito(5L, "Ana");
        assertEquals(5L, o.getIdHabito().longValue());
        assertEquals("Ana", o.getNombre());
        assertEquals(2, o.getDiasSemana().length);
    }

    @Test
    void toStringMuestraLosAtributos() {
        String texto = Datos.habito(1L, "Ana").toString();
        assertTrue(texto.startsWith("Habito{"));
        assertTrue(texto.contains("idHabito=1"));
        assertTrue(texto.contains("nombre='Ana'"));
        assertTrue(texto.contains("polaridad='INCORPORAR'"));
        assertTrue(texto.contains("diasSemana=[LUNES, MIERCOLES]"));
    }

    @Test
    void equalsYHashCode() {
        Habito a = Datos.habito(1L, "Ana");
        Habito igual = Datos.habito(1L, "Beto");
        Habito distinto = Datos.habito(2L, "Ana");
        assertEquals(a, a);
        assertEquals(a, igual);
        assertEquals(a.hashCode(), igual.hashCode());
        assertNotEquals(a, distinto);
        assertNotEquals(a, null);
        assertNotEquals(a, "texto");
    }

    @Test
    void crudRegistro() {
        Habito owner = Datos.habito(1L, "Base");
        RegistroCumplimiento a = Datos.registroCumplimiento(1L, "Ana");
        RegistroCumplimiento b = Datos.registroCumplimiento(2L, "Beto");
        assertTrue(owner.agregarRegistro(a));
        assertTrue(owner.agregarRegistro(b));
        assertEquals(2, owner.getTotalRegistros());
        assertEquals(2, owner.getRegistros().length);
        assertFalse(owner.agregarRegistro(Datos.registroCumplimiento(1L, "Otro")));
        assertFalse(owner.agregarRegistro(null));
        assertSame(a, owner.consultarRegistro(1L));
        assertNull(owner.consultarRegistro(99L));
        RegistroCumplimiento cambio = Datos.registroCumplimiento(1L, "Nuevo");
        assertTrue(owner.editarRegistro(cambio));
        assertSame(cambio, owner.consultarRegistro(1L));
        assertFalse(owner.editarRegistro(Datos.registroCumplimiento(99L, "Nada")));
        assertEquals(3L, owner.siguienteIdRegistro());
        assertTrue(owner.eliminarRegistro(1L));
        assertNull(owner.consultarRegistro(1L));
        assertEquals(1, owner.getTotalRegistros());
        assertTrue(owner.eliminarRegistro(b));
        assertEquals(0, owner.getTotalRegistros());
        assertFalse(owner.eliminarRegistro(1L));
    }

    @Test
    void noPermiteDosRegistrosEnLaMismaFecha() {
        Habito habito = Datos.habito(1L, "Ana");
        assertTrue(habito.registrarCumplimiento(LocalDate.of(2026, 3, 1), true));
        assertFalse(habito.registrarCumplimiento(LocalDate.of(2026, 3, 1), false));
        assertFalse(habito.registrarCumplimiento(null, true));
        assertEquals(1, habito.getTotalRegistros());
    }

    @Test
    void crudMeta() {
        Habito owner = Datos.habito(1L, "Base");
        MetaHabito a = Datos.metaHabito(1L, "Ana");
        MetaHabito b = Datos.metaHabito(2L, "Beto");
        assertTrue(owner.agregarMeta(a));
        assertTrue(owner.agregarMeta(b));
        assertEquals(2, owner.getTotalMetas());
        assertEquals(2, owner.getMetas().length);
        assertFalse(owner.agregarMeta(Datos.metaHabito(1L, "Otro")));
        assertFalse(owner.agregarMeta(null));
        assertSame(a, owner.consultarMeta(1L));
        assertNull(owner.consultarMeta(99L));
        MetaHabito cambio = Datos.metaHabito(1L, "Nuevo");
        assertTrue(owner.editarMeta(cambio));
        assertSame(cambio, owner.consultarMeta(1L));
        assertFalse(owner.editarMeta(Datos.metaHabito(99L, "Nada")));
        assertEquals(3L, owner.siguienteIdMeta());
        assertTrue(owner.eliminarMeta(1L));
        assertNull(owner.consultarMeta(1L));
        assertEquals(1, owner.getTotalMetas());
        assertTrue(owner.eliminarMeta(b));
        assertEquals(0, owner.getTotalMetas());
        assertFalse(owner.eliminarMeta(1L));
    }

    @Test
    void editarHabitoConParametrosYConObjeto() {
        Habito habito = Datos.habito(1L, "Ana");
        habito.editarHabito("Beto", "Nueva", "EVITAR");
        assertEquals("Beto", habito.getNombre());
        assertEquals("EVITAR", habito.getPolaridad());
        habito.editarHabito(Datos.habito(9L, "Carlos"));
        assertEquals("Carlos", habito.getNombre());
        assertEquals(1L, habito.getIdHabito().longValue());
    }

    @Test
    void habitosDeDistintoTipoNoSonIguales() {
        assertNotEquals(Datos.estudio(1L, "Ana"), Datos.higiene(1L, "Ana"));
        assertNotEquals(Datos.habito(1L, "Ana"), Datos.estudio(1L, "Ana"));
    }
}
