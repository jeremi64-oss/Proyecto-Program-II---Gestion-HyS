package ec.edu.uce.sghs.test;

import ec.edu.uce.sghs.util.Validador;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidadorTest {

    @Test
    void correo() {
        assertTrue(Validador.validarCorreo("ana@uce.edu.ec"));
        assertTrue(Validador.validarCorreo(" ANA.perez@UCE.edu.ec "));
        assertFalse(Validador.validarCorreo("ana@gmail.com"));
        assertFalse(Validador.validarCorreo("ana uce.edu.ec"));
        assertFalse(Validador.validarCorreo(""));
        assertFalse(Validador.validarCorreo(null));
    }

    @Test
    void password() {
        assertTrue(Validador.validarPassword("clave1234"));
        assertFalse(Validador.validarPassword("clave12"));
        assertFalse(Validador.validarPassword("sololetras"));
        assertFalse(Validador.validarPassword("12345678"));
        assertFalse(Validador.validarPassword("clave 1234"));
        assertFalse(Validador.validarPassword(null));
    }

    @Test
    void textoYNombre() {
        assertTrue(Validador.validarTextoGeneral("Maria José"));
        assertFalse(Validador.validarTextoGeneral("Maria2"));
        assertFalse(Validador.validarTextoGeneral("  "));
        assertTrue(Validador.validarNombre("Estudio POO 2"));
        assertFalse(Validador.validarNombre("A"));
        assertFalse(Validador.validarNombre("Nombre@raro"));
        assertFalse(Validador.validarNombre("x".repeat(51)));
    }

    @Test
    void numeros() {
        assertTrue(Validador.validarEntero("-12"));
        assertFalse(Validador.validarEntero("1.5"));
        assertTrue(Validador.validarEnteroPositivo("15"));
        assertFalse(Validador.validarEnteroPositivo("0"));
        assertFalse(Validador.validarEnteroPositivo("-3"));
        assertTrue(Validador.validarDecimal("7.5"));
        assertTrue(Validador.validarDecimal("7,5"));
        assertTrue(Validador.validarDecimal("8"));
        assertFalse(Validador.validarDecimal("abc"));
        assertFalse(Validador.validarDecimal("-1"));
    }

    @Test
    void horaYFecha() {
        assertTrue(Validador.validarHora("00:00"));
        assertTrue(Validador.validarHora("23:59"));
        assertFalse(Validador.validarHora("24:00"));
        assertFalse(Validador.validarHora("7:30"));
        assertFalse(Validador.validarHora("12:60"));
        assertTrue(Validador.validarFecha("2026-11-26"));
        assertFalse(Validador.validarFecha("2026-13-01"));
        assertFalse(Validador.validarFecha("26-11-2026"));
    }

    @Test
    void diasPolaridadRolYSiNo() {
        assertTrue(Validador.validarDia("lunes"));
        assertFalse(Validador.validarDia("Lunesx"));
        assertTrue(Validador.validarListaDias("LUNES, miercoles ,VIERNES"));
        assertFalse(Validador.validarListaDias("LUNES,"));
        assertFalse(Validador.validarListaDias("LUNES MARTES"));
        assertTrue(Validador.validarPolaridad("evitar"));
        assertFalse(Validador.validarPolaridad("POSITIVO"));
        assertTrue(Validador.validarRol("administrador"));
        assertFalse(Validador.validarRol("INVITADO"));
        assertTrue(Validador.validarSiNo("S"));
        assertFalse(Validador.validarSiNo("si"));
    }
}
