package ec.edu.uce.sghs.test;

import ec.edu.uce.sghs.dominio.*;

import java.time.LocalDate;
import java.time.LocalTime;

/** Fabrica de objetos de prueba. El parametro "s" debe contener solo letras. */
public class Datos {

    private static final String[] DIAS = {"LUNES", "MIERCOLES"};

    public static Rol rol(long id, String s) {
        return new Rol(id, "ESTUDIANTE", s);
    }

    public static Usuario usuario(long id, String s) {
        return new Usuario(id, s, s.toLowerCase() + "@uce.edu.ec", "hash" + id, true, 0, false, null);
    }

    public static Habito habito(long id, String s) {
        return new Habito(id, s, "Descripcion", "INCORPORAR", DIAS, 0, true);
    }

    public static HabitoEstudio estudio(long id, String s) {
        return new HabitoEstudio(id, s, "Descripcion", "INCORPORAR", DIAS, 0, true, "Java", 45, 10);
    }

    public static HabitoHigiene higiene(long id, String s) {
        return new HabitoHigiene(id, s, "Descripcion", "INCORPORAR", DIAS, 0, true, "Dientes", 3, 5);
    }

    public static HabitoAlimenticio alimenticio(long id, String s) {
        return new HabitoAlimenticio(id, s, "Descripcion", "INCORPORAR", DIAS, 0, true, "Almuerzo", 2, LocalTime.of(13, 0));
    }

    public static HabitoRecreativo recreativo(long id, String s) {
        return new HabitoRecreativo(id, s, "Descripcion", "EVITAR", DIAS, 0, true, "Futbol", 60, true);
    }

    public static RegistroCumplimiento registroCumplimiento(long id, String s) {
        return new RegistroCumplimiento(id, LocalDate.of(2026, 1, 1).plusDays(id), true);
    }

    public static RegistroSueno registroSueno(long id, String s) {
        return new RegistroSueno(id, LocalDate.of(2026, 1, 1).plusDays(id), LocalTime.of(22, 0), LocalTime.of(6, 0), 8.0);
    }

    public static MetaSueno metaSueno(long id, String s) {
        return new MetaSueno(id, s, 8.0, "horas", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 31),
                LocalTime.of(22, 0), LocalTime.of(6, 0), 8.0);
    }

    public static MetaHabito metaHabito(long id, String s) {
        return new MetaHabito(id, s, 5.0, "dias", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 31), 5, 3);
    }

    public static RutinaSueno rutina(long id, String s) {
        return new RutinaSueno(id, s, DIAS, LocalTime.of(22, 0), LocalTime.of(6, 0), true, 8.0, null);
    }

    public static PlanItem planItem(long id, String dia) {
        return new PlanItem(id, dia, LocalTime.of(8, 0), LocalTime.of(9, 0), "PENDIENTE", null);
    }

    public static CronogramaSemanal cronograma(long id, String s) {
        return new CronogramaSemanal(id, s, "Descripcion", LocalDate.of(2026, 1, 5), 0.0, null);
    }

    public static CatalogoHabitos catalogo(long id, String s) {
        return new CatalogoHabitos(id, s, "1.0");
    }

    public static MetaSMART metaSmart(long id, String s) {
        return new MetaSMART(id, s, 8.0, "horas", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 31));
    }
}
