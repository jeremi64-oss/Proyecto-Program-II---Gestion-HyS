package ec.edu.uce.sghs.test;

import ec.edu.uce.sghs.dominio.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class PlanItemTest {

    @Test
    void constructorSinArgumentosUsaValoresPorDefecto() {
        PlanItem o = new PlanItem();
        assertEquals(0L, o.getIdPlanItem().longValue());
        assertEquals("PENDIENTE", o.getEstado());
        assertNull(o.getHabito());
    }

    @Test
    void constructorConArgumentosAsignaLosValores() {
        PlanItem o = Datos.planItem(5L, "Ana");
        assertEquals(5L, o.getIdPlanItem().longValue());
        assertEquals("Ana", o.getDiaSemana());
        assertEquals(LocalTime.of(9, 0), o.getHoraFin());
    }

    @Test
    void toStringMuestraLosAtributos() {
        String texto = Datos.planItem(1L, "Ana").toString();
        assertTrue(texto.startsWith("PlanItem{"));
        assertTrue(texto.contains("idPlanItem=1"));
        assertTrue(texto.contains("diaSemana='Ana'"));
        assertTrue(texto.contains("horaInicio=08:00"));
        assertTrue(texto.contains("estado='PENDIENTE'"));
        assertTrue(texto.contains("habito=null"));
    }

    @Test
    void equalsYHashCode() {
        PlanItem a = Datos.planItem(1L, "Ana");
        PlanItem igual = Datos.planItem(1L, "Beto");
        PlanItem distinto = Datos.planItem(2L, "Ana");
        assertEquals(a, a);
        assertEquals(a, igual);
        assertEquals(a.hashCode(), igual.hashCode());
        assertNotEquals(a, distinto);
        assertNotEquals(a, null);
        assertNotEquals(a, "texto");
    }

    @Test
    void asociaUnHabitoComoRelacionUnoAUno() {
        PlanItem item = Datos.planItem(1L, "LUNES");
        Habito habito = Datos.estudio(7L, "Ana");
        item.setHabito(habito);
        assertSame(habito, item.getHabito());
        assertTrue(item.toString().contains("habito=7"));
    }

    @Test
    void marcarCompletadoYReprogramar() {
        PlanItem item = Datos.planItem(1L, "LUNES");
        item.marcarCompletado();
        assertEquals("COMPLETADO", item.getEstado());
        item.reprogramar("MARTES", LocalTime.of(10, 0), LocalTime.of(11, 0));
        assertEquals("MARTES", item.getDiaSemana());
        item.reprogramar(Datos.planItem(2L, "VIERNES"));
        assertEquals("VIERNES", item.getDiaSemana());
        assertEquals(LocalTime.of(8, 0), item.getHoraInicio());
    }
}
