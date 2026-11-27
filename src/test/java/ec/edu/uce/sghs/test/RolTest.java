package ec.edu.uce.sghs.test;

import ec.edu.uce.sghs.dominio.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class RolTest {

    @Test
    void constructorSinArgumentosUsaValoresPorDefecto() {
        Rol o = new Rol();
        assertEquals(0L, o.getIdRol().longValue());
        assertEquals("ESTUDIANTE", o.getTipo());
    }

    @Test
    void constructorConArgumentosAsignaLosValores() {
        Rol o = Datos.rol(5L, "Ana");
        assertEquals(5L, o.getIdRol().longValue());
        assertEquals("Ana", o.getDescripcion());
    }

    @Test
    void toStringMuestraLosAtributos() {
        String texto = Datos.rol(1L, "Ana").toString();
        assertTrue(texto.startsWith("Rol{"));
        assertTrue(texto.contains("idRol=1"));
        assertTrue(texto.contains("tipo='ESTUDIANTE'"));
    }

    @Test
    void equalsYHashCode() {
        Rol a = Datos.rol(1L, "Ana");
        Rol igual = Datos.rol(1L, "Beto");
        Rol distinto = Datos.rol(2L, "Ana");
        assertEquals(a, a);
        assertEquals(a, igual);
        assertEquals(a.hashCode(), igual.hashCode());
        assertNotEquals(a, distinto);
        assertNotEquals(a, null);
        assertNotEquals(a, "texto");
    }

    @Test
    void esAdministradorSegunElTipo() {
        assertFalse(new Rol(1L, "ESTUDIANTE", "x").esAdministrador());
        assertTrue(new Rol(2L, "administrador", "x").esAdministrador());
    }
}
