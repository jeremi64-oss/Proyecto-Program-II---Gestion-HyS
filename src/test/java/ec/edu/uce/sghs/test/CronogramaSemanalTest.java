package ec.edu.uce.sghs.test;

import ec.edu.uce.sghs.dominio.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class CronogramaSemanalTest {

    @Test
    void constructorSinArgumentosUsaValoresPorDefecto() {
        CronogramaSemanal o = new CronogramaSemanal();
        assertEquals(0L, o.getIdCronograma().longValue());
        assertNull(o.getMetaSueno());
    }

    @Test
    void constructorConArgumentosAsignaLosValores() {
        CronogramaSemanal o = Datos.cronograma(5L, "Ana");
        assertEquals(5L, o.getIdCronograma().longValue());
        assertEquals("Ana", o.getNombre());
    }

    @Test
    void toStringMuestraLosAtributos() {
        String texto = Datos.cronograma(1L, "Ana").toString();
        assertTrue(texto.startsWith("CronogramaSemanal{"));
        assertTrue(texto.contains("idCronograma=1"));
        assertTrue(texto.contains("nombre='Ana'"));
        assertTrue(texto.contains("fechaInicioSemana=2026-01-05"));
        assertTrue(texto.contains("metaSueno=null"));
        assertTrue(texto.contains("totalPlanItems=0"));
    }

    @Test
    void equalsYHashCode() {
        CronogramaSemanal a = Datos.cronograma(1L, "Ana");
        CronogramaSemanal igual = Datos.cronograma(1L, "Beto");
        CronogramaSemanal distinto = Datos.cronograma(2L, "Ana");
        assertEquals(a, a);
        assertEquals(a, igual);
        assertEquals(a.hashCode(), igual.hashCode());
        assertNotEquals(a, distinto);
        assertNotEquals(a, null);
        assertNotEquals(a, "texto");
    }

    @Test
    void crudPlanItem() {
        CronogramaSemanal owner = Datos.cronograma(1L, "Base");
        PlanItem a = Datos.planItem(1L, "Ana");
        PlanItem b = Datos.planItem(2L, "Beto");
        assertTrue(owner.agregarPlanItem(a));
        assertTrue(owner.agregarPlanItem(b));
        assertEquals(2, owner.getTotalPlanItems());
        assertEquals(2, owner.getPlanItems().length);
        assertFalse(owner.agregarPlanItem(Datos.planItem(1L, "Otro")));
        assertFalse(owner.agregarPlanItem(null));
        assertSame(a, owner.consultarPlanItem(1L));
        assertNull(owner.consultarPlanItem(99L));
        PlanItem cambio = Datos.planItem(1L, "Nuevo");
        assertTrue(owner.editarPlanItem(cambio));
        assertSame(cambio, owner.consultarPlanItem(1L));
        assertFalse(owner.editarPlanItem(Datos.planItem(99L, "Nada")));
        assertEquals(3L, owner.siguienteIdPlanItem());
        assertTrue(owner.eliminarPlanItem(1L));
        assertNull(owner.consultarPlanItem(1L));
        assertEquals(1, owner.getTotalPlanItems());
        assertTrue(owner.eliminarPlanItem(b));
        assertEquals(0, owner.getTotalPlanItems());
        assertFalse(owner.eliminarPlanItem(1L));
    }

    @Test
    void noPermiteIntervalosSuperpuestosEnElMismoDia() {
        CronogramaSemanal c = Datos.cronograma(1L, "Ana");
        assertTrue(c.agregarPlanItem(Datos.planItem(1L, "LUNES")));
        assertFalse(c.agregarPlanItem(Datos.planItem(2L, "LUNES")));
        assertTrue(c.agregarPlanItem(Datos.planItem(3L, "MARTES")));
        assertTrue(c.agregarPlanItem(new PlanItem(4L, "LUNES", LocalTime.of(9, 0), LocalTime.of(10, 0), "PENDIENTE", null)));
        assertEquals(3, c.getTotalPlanItems());
    }

    @Test
    void asociaUnaMetaDeSuenoComoRelacionUnoAUno() {
        CronogramaSemanal c = Datos.cronograma(1L, "Ana");
        MetaSueno meta = Datos.metaSueno(3L, "Beto");
        c.setMetaSueno(meta);
        assertSame(meta, c.getMetaSueno());
        assertTrue(c.toString().contains("metaSueno=3"));
    }
}
