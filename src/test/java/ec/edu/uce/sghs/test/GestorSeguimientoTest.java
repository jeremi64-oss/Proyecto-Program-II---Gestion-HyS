package ec.edu.uce.sghs.test;

import ec.edu.uce.sghs.dominio.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class GestorSeguimientoTest {

    @Test
    void constructorSinArgumentosUsaValoresPorDefecto() {
        GestorSeguimiento g = new GestorSeguimiento();
        assertNotNull(g.getCatalogo());
        assertEquals(0, g.getTotalUsuarios());
    }

    @Test
    void constructorConArgumentosAsignaElCatalogo() {
        CatalogoHabitos catalogo = Datos.catalogo(7L, "Ana");
        GestorSeguimiento g = new GestorSeguimiento(catalogo);
        assertSame(catalogo, g.getCatalogo());
    }

    @Test
    void toStringMuestraLosAtributos() {
        String texto = new GestorSeguimiento(Datos.catalogo(7L, "Ana")).toString();
        assertTrue(texto.startsWith("GestorSeguimiento{"));
        assertTrue(texto.contains("catalogo=7"));
        assertTrue(texto.contains("totalUsuarios=0"));
    }

    @Test
    void equalsYHashCode() {
        GestorSeguimiento a = new GestorSeguimiento(Datos.catalogo(1L, "Ana"));
        GestorSeguimiento igual = new GestorSeguimiento(Datos.catalogo(1L, "Beto"));
        GestorSeguimiento distinto = new GestorSeguimiento(Datos.catalogo(2L, "Ana"));
        assertEquals(a, igual);
        assertEquals(a.hashCode(), igual.hashCode());
        assertNotEquals(a, distinto);
        assertNotEquals(a, null);
        assertNotEquals(a, "texto");
    }

    @Test
    void crudUsuario() {
        GestorSeguimiento owner = new GestorSeguimiento();
        Usuario a = Datos.usuario(1L, "Ana");
        Usuario b = Datos.usuario(2L, "Beto");
        assertTrue(owner.agregarUsuario(a));
        assertTrue(owner.agregarUsuario(b));
        assertEquals(2, owner.getTotalUsuarios());
        assertEquals(2, owner.getUsuarios().length);
        assertFalse(owner.agregarUsuario(Datos.usuario(1L, "Otro")));
        assertFalse(owner.agregarUsuario(null));
        assertSame(a, owner.consultarUsuario(1L));
        assertNull(owner.consultarUsuario(99L));
        Usuario cambio = Datos.usuario(1L, "Nuevo");
        assertTrue(owner.editarUsuario(cambio));
        assertSame(cambio, owner.consultarUsuario(1L));
        assertFalse(owner.editarUsuario(Datos.usuario(99L, "Nada")));
        assertEquals(3L, owner.siguienteIdUsuario());
        assertTrue(owner.eliminarUsuario(1L));
        assertNull(owner.consultarUsuario(1L));
        assertEquals(1, owner.getTotalUsuarios());
        assertTrue(owner.eliminarUsuario(b));
        assertEquals(0, owner.getTotalUsuarios());
        assertFalse(owner.eliminarUsuario(1L));
    }

    @Test
    void noPermiteUsuariosDuplicadosNiDatosInvalidos() {
        GestorSeguimiento g = new GestorSeguimiento();
        assertTrue(g.agregarUsuario(Datos.usuario(1L, "Ana")));
        assertFalse(g.agregarUsuario(Datos.usuario(2L, "Ana")));
        assertFalse(g.agregarUsuario(Datos.usuario(1L, "Beto")));
        assertFalse(g.agregarUsuario(new Usuario(3L, "Carlos", "carlos@gmail.com", "h", true, 0, false, null)));
        assertFalse(g.agregarUsuario(new Usuario(3L, "1", "carlos@uce.edu.ec", "h", true, 0, false, null)));
        assertEquals(1, g.getTotalUsuarios());
        assertTrue(g.existeDuplicadoUsuario(Datos.usuario(5L, "Ana"), 5L));
        assertFalse(g.existeDuplicadoUsuario(Datos.usuario(1L, "Ana"), 1L));
    }

    @Test
    void gestionarCuentaSoloLoHaceUnAdministrador() {
        GestorSeguimiento g = new GestorSeguimiento();
        Usuario admin = Datos.usuario(1L, "Ana");
        admin.setRol(new Rol(1L, "ADMINISTRADOR", "x"));
        Usuario estudiante = Datos.usuario(2L, "Beto");
        estudiante.setRol(new Rol(2L, "ESTUDIANTE", "x"));
        g.agregarUsuario(admin);
        g.agregarUsuario(estudiante);
        assertTrue(g.gestionarCuenta(admin, estudiante, false));
        assertFalse(estudiante.isActivo());
        assertFalse(g.gestionarCuenta(estudiante, admin, false));
        assertFalse(g.gestionarCuenta(admin, Datos.usuario(9L, "Carlos"), false));
        assertFalse(g.gestionarCuenta(null, estudiante, true));
    }

    @Test
    void asignarRolConStringYConObjeto() {
        GestorSeguimiento g = new GestorSeguimiento();
        Usuario admin = Datos.usuario(1L, "Ana");
        admin.setRol(new Rol(1L, "ADMINISTRADOR", "x"));
        Usuario estudiante = Datos.usuario(2L, "Beto");
        g.agregarUsuario(admin);
        g.agregarUsuario(estudiante);
        assertTrue(g.asignarRol(admin, estudiante, "ADMINISTRADOR"));
        assertTrue(estudiante.tieneRol("ADMINISTRADOR"));
        assertTrue(g.asignarRol(admin, estudiante, new Rol(5L, "ESTUDIANTE", "x")));
        assertTrue(estudiante.tieneRol("ESTUDIANTE"));
        assertFalse(g.asignarRol(admin, estudiante, "INVITADO"));
        assertFalse(g.asignarRol(estudiante, admin, "ESTUDIANTE"));
    }

    @Test
    void registrarSuenoCreaElRegistroYNoPermiteFechasRepetidas() {
        GestorSeguimiento g = new GestorSeguimiento();
        Usuario u = Datos.usuario(1L, "Ana");
        g.agregarUsuario(u);
        LocalDate fecha = LocalDate.of(2026, 5, 1);
        assertTrue(g.registrarSueno(u, fecha, LocalTime.of(23, 0), LocalTime.of(7, 0)));
        assertFalse(g.registrarSueno(u, fecha, LocalTime.of(23, 0), LocalTime.of(7, 0)));
        assertFalse(g.registrarSueno(Datos.usuario(9L, "Beto"), fecha, LocalTime.of(23, 0), LocalTime.of(7, 0)));
        assertEquals(1, u.getTotalRegistrosSueno());
        assertEquals(8.0, u.consultarRegistroSueno(1L).getHorasDormidas(), 0.001);
    }
}
