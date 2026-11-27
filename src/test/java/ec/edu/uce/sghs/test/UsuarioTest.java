package ec.edu.uce.sghs.test;

import ec.edu.uce.sghs.dominio.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioTest {

    @Test
    void constructorSinArgumentosUsaValoresPorDefecto() {
        Usuario o = new Usuario();
        assertEquals(0L, o.getIdUsuario().longValue());
        assertTrue(o.isActivo());
        assertFalse(o.isBloqueado());
        assertNull(o.getRol());
    }

    @Test
    void constructorConArgumentosAsignaLosValores() {
        Usuario o = Datos.usuario(5L, "Ana");
        assertEquals(5L, o.getIdUsuario().longValue());
        assertEquals("ana@uce.edu.ec", o.getCorreo());
        assertEquals(0, o.getIntentosFallidos());
    }

    @Test
    void toStringMuestraLosAtributos() {
        String texto = Datos.usuario(1L, "Ana").toString();
        assertTrue(texto.startsWith("Usuario{"));
        assertTrue(texto.contains("idUsuario=1"));
        assertTrue(texto.contains("nombre='Ana'"));
        assertTrue(texto.contains("correo='ana@uce.edu.ec'"));
        assertTrue(texto.contains("intentosFallidos=0"));
        assertTrue(texto.contains("bloqueado=false"));
        assertTrue(texto.contains("rol=null"));
        assertTrue(texto.contains("totalHabitos=0"));
    }

    @Test
    void equalsYHashCode() {
        Usuario a = Datos.usuario(1L, "Ana");
        Usuario igual = Datos.usuario(2L, "Ana");
        Usuario distinto = Datos.usuario(1L, "Beto");
        assertEquals(a, a);
        assertEquals(a, igual);
        assertEquals(a.hashCode(), igual.hashCode());
        assertNotEquals(a, distinto);
        assertNotEquals(a, null);
        assertNotEquals(a, "texto");
    }

    @Test
    void crudHabito() {
        Usuario owner = Datos.usuario(1L, "Base");
        Habito a = Datos.estudio(1L, "Ana");
        Habito b = Datos.estudio(2L, "Beto");
        assertTrue(owner.agregarHabito(a));
        assertTrue(owner.agregarHabito(b));
        assertEquals(2, owner.getTotalHabitos());
        assertEquals(2, owner.getHabitos().length);
        assertFalse(owner.agregarHabito(Datos.estudio(1L, "Otro")));
        assertFalse(owner.agregarHabito(null));
        assertSame(a, owner.consultarHabito(1L));
        assertNull(owner.consultarHabito(99L));
        Habito cambio = Datos.estudio(1L, "Nuevo");
        assertTrue(owner.editarHabito(cambio));
        assertSame(cambio, owner.consultarHabito(1L));
        assertFalse(owner.editarHabito(Datos.estudio(99L, "Nada")));
        assertEquals(3L, owner.siguienteIdHabito());
        assertTrue(owner.eliminarHabito(1L));
        assertNull(owner.consultarHabito(1L));
        assertEquals(1, owner.getTotalHabitos());
        assertTrue(owner.eliminarHabito(b));
        assertEquals(0, owner.getTotalHabitos());
        assertFalse(owner.eliminarHabito(1L));
    }

    @Test
    void noPermiteDosHabitosConElMismoNombre() {
        Usuario owner = new Usuario();
        assertTrue(owner.agregarHabito(Datos.estudio(1L, "Ana")));
        assertFalse(owner.agregarHabito(Datos.higiene(2L, "ANA")));
        assertTrue(owner.agregarHabito(Datos.higiene(2L, "Beto")));
        assertTrue(owner.existeDuplicadoHabito(Datos.higiene(3L, "ana"), 3L));
        assertFalse(owner.existeDuplicadoHabito(Datos.higiene(1L, "ana"), 1L));
    }

    @Test
    void crudCronograma() {
        Usuario owner = Datos.usuario(1L, "Base");
        CronogramaSemanal a = Datos.cronograma(1L, "Ana");
        CronogramaSemanal b = Datos.cronograma(2L, "Beto");
        assertTrue(owner.agregarCronograma(a));
        assertTrue(owner.agregarCronograma(b));
        assertEquals(2, owner.getTotalCronogramas());
        assertEquals(2, owner.getCronogramas().length);
        assertFalse(owner.agregarCronograma(Datos.cronograma(1L, "Otro")));
        assertFalse(owner.agregarCronograma(null));
        assertSame(a, owner.consultarCronograma(1L));
        assertNull(owner.consultarCronograma(99L));
        CronogramaSemanal cambio = Datos.cronograma(1L, "Nuevo");
        assertTrue(owner.editarCronograma(cambio));
        assertSame(cambio, owner.consultarCronograma(1L));
        assertFalse(owner.editarCronograma(Datos.cronograma(99L, "Nada")));
        assertEquals(3L, owner.siguienteIdCronograma());
        assertTrue(owner.eliminarCronograma(1L));
        assertNull(owner.consultarCronograma(1L));
        assertEquals(1, owner.getTotalCronogramas());
        assertTrue(owner.eliminarCronograma(b));
        assertEquals(0, owner.getTotalCronogramas());
        assertFalse(owner.eliminarCronograma(1L));
    }

    @Test
    void crudMetaSueno() {
        Usuario owner = Datos.usuario(1L, "Base");
        MetaSueno a = Datos.metaSueno(1L, "Ana");
        MetaSueno b = Datos.metaSueno(2L, "Beto");
        assertTrue(owner.agregarMetaSueno(a));
        assertTrue(owner.agregarMetaSueno(b));
        assertEquals(2, owner.getTotalMetasSueno());
        assertEquals(2, owner.getMetasSueno().length);
        assertFalse(owner.agregarMetaSueno(Datos.metaSueno(1L, "Otro")));
        assertFalse(owner.agregarMetaSueno(null));
        assertSame(a, owner.consultarMetaSueno(1L));
        assertNull(owner.consultarMetaSueno(99L));
        MetaSueno cambio = Datos.metaSueno(1L, "Nuevo");
        assertTrue(owner.editarMetaSueno(cambio));
        assertSame(cambio, owner.consultarMetaSueno(1L));
        assertFalse(owner.editarMetaSueno(Datos.metaSueno(99L, "Nada")));
        assertEquals(3L, owner.siguienteIdMetaSueno());
        assertTrue(owner.eliminarMetaSueno(1L));
        assertNull(owner.consultarMetaSueno(1L));
        assertEquals(1, owner.getTotalMetasSueno());
        assertTrue(owner.eliminarMetaSueno(b));
        assertEquals(0, owner.getTotalMetasSueno());
        assertFalse(owner.eliminarMetaSueno(1L));
    }

    @Test
    void crudRutina() {
        Usuario owner = Datos.usuario(1L, "Base");
        RutinaSueno a = Datos.rutina(1L, "Ana");
        RutinaSueno b = Datos.rutina(2L, "Beto");
        assertTrue(owner.agregarRutina(a));
        assertTrue(owner.agregarRutina(b));
        assertEquals(2, owner.getTotalRutinas());
        assertEquals(2, owner.getRutinas().length);
        assertFalse(owner.agregarRutina(Datos.rutina(1L, "Otro")));
        assertFalse(owner.agregarRutina(null));
        assertSame(a, owner.consultarRutina(1L));
        assertNull(owner.consultarRutina(99L));
        RutinaSueno cambio = Datos.rutina(1L, "Nuevo");
        assertTrue(owner.editarRutina(cambio));
        assertSame(cambio, owner.consultarRutina(1L));
        assertFalse(owner.editarRutina(Datos.rutina(99L, "Nada")));
        assertEquals(3L, owner.siguienteIdRutina());
        assertTrue(owner.eliminarRutina(1L));
        assertNull(owner.consultarRutina(1L));
        assertEquals(1, owner.getTotalRutinas());
        assertTrue(owner.eliminarRutina(b));
        assertEquals(0, owner.getTotalRutinas());
        assertFalse(owner.eliminarRutina(1L));
    }

    @Test
    void crudRegistroSueno() {
        Usuario owner = Datos.usuario(1L, "Base");
        RegistroSueno a = Datos.registroSueno(1L, "Ana");
        RegistroSueno b = Datos.registroSueno(2L, "Beto");
        assertTrue(owner.agregarRegistroSueno(a));
        assertTrue(owner.agregarRegistroSueno(b));
        assertEquals(2, owner.getTotalRegistrosSueno());
        assertEquals(2, owner.getRegistrosSueno().length);
        assertFalse(owner.agregarRegistroSueno(Datos.registroSueno(1L, "Otro")));
        assertFalse(owner.agregarRegistroSueno(null));
        assertSame(a, owner.consultarRegistroSueno(1L));
        assertNull(owner.consultarRegistroSueno(99L));
        RegistroSueno cambio = Datos.registroSueno(1L, "Nuevo");
        assertTrue(owner.editarRegistroSueno(cambio));
        assertSame(cambio, owner.consultarRegistroSueno(1L));
        assertFalse(owner.editarRegistroSueno(Datos.registroSueno(99L, "Nada")));
        assertEquals(3L, owner.siguienteIdRegistroSueno());
        assertTrue(owner.eliminarRegistroSueno(1L));
        assertNull(owner.consultarRegistroSueno(1L));
        assertEquals(1, owner.getTotalRegistrosSueno());
        assertTrue(owner.eliminarRegistroSueno(b));
        assertEquals(0, owner.getTotalRegistrosSueno());
        assertFalse(owner.eliminarRegistroSueno(1L));
    }

    @Test
    void asociaUnRolComoRelacionUnoAUno() {
        Usuario u = Datos.usuario(1L, "Ana");
        assertFalse(u.tieneRol("ESTUDIANTE"));
        u.setRol(new Rol(1L, "ESTUDIANTE", "x"));
        assertTrue(u.tieneRol("estudiante"));
        assertFalse(u.tieneRol("ADMINISTRADOR"));
        assertTrue(u.toString().contains("rol=ESTUDIANTE"));
    }

    @Test
    void correosIgualesSinImportarMayusculas() {
        Usuario a = new Usuario(1L, "Ana", "ANA@uce.edu.ec", "h", true, 0, false, null);
        assertEquals(a, Datos.usuario(2L, "Ana"));
        assertEquals(a.hashCode(), Datos.usuario(2L, "Ana").hashCode());
    }

    @Test
    void actualizarPerfilConParametrosYConObjeto() {
        Usuario u = Datos.usuario(1L, "Ana");
        u.actualizarPerfil("Beto", "beto@uce.edu.ec");
        assertEquals("Beto", u.getNombre());
        u.actualizarPerfil(Datos.usuario(9L, "Carlos"));
        assertEquals("carlos@uce.edu.ec", u.getCorreo());
        assertEquals(1L, u.getIdUsuario().longValue());
    }
}
