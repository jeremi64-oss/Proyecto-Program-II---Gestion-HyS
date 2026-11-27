package ec.edu.uce.sghs.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Validaciones de datos de entrada con las clases Pattern y Matcher.
 */
public class Validador {

    private static final String DIA = "(LUNES|MARTES|MIERCOLES|JUEVES|VIERNES|SABADO|DOMINGO)";

    private static final Pattern CORREO = Pattern.compile("^[\\w._%+-]+@uce\\.edu\\.ec$", Pattern.CASE_INSENSITIVE);
    private static final Pattern PASSWORD = Pattern.compile("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,}$");
    private static final Pattern TEXTO = Pattern.compile("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$");
    private static final Pattern NOMBRE = Pattern.compile("^[a-zA-ZáéíóúÁÉÍÓÚñÑ0-9 ]{2,50}$");
    private static final Pattern ENTERO = Pattern.compile("^-?\\d+$");
    private static final Pattern ENTERO_POSITIVO = Pattern.compile("^[1-9]\\d*$");
    private static final Pattern DECIMAL = Pattern.compile("^\\d+([.,]\\d+)?$");
    private static final Pattern HORA = Pattern.compile("^([01]\\d|2[0-3]):[0-5]\\d$");
    private static final Pattern FECHA = Pattern.compile("^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])$");
    private static final Pattern DIA_SEMANA = Pattern.compile("^" + DIA + "$", Pattern.CASE_INSENSITIVE);
    private static final Pattern LISTA_DIAS = Pattern.compile("^" + DIA + "(\\s*,\\s*" + DIA + ")*$", Pattern.CASE_INSENSITIVE);
    private static final Pattern POLARIDAD = Pattern.compile("^(INCORPORAR|EVITAR)$", Pattern.CASE_INSENSITIVE);
    private static final Pattern ROL = Pattern.compile("^(ESTUDIANTE|ADMINISTRADOR)$", Pattern.CASE_INSENSITIVE);
    private static final Pattern SI_NO = Pattern.compile("^[sSnN]$");

    private static boolean coincide(Pattern patron, String texto) {
        if (texto == null || texto.isBlank()) {
            return false;
        }
        Matcher matcher = patron.matcher(texto.strip());
        return matcher.matches();
    }

    public static boolean validarCorreo(String correo) {
        return coincide(CORREO, correo);
    }

    public static boolean validarPassword(String password) {
        if (password == null) {
            return false;
        }
        Matcher matcher = PASSWORD.matcher(password);
        return matcher.matches();
    }

    public static boolean validarTextoGeneral(String texto) {
        return coincide(TEXTO, texto);
    }

    public static boolean validarNombre(String nombre) {
        return coincide(NOMBRE, nombre);
    }

    public static boolean validarEntero(String texto) {
        return coincide(ENTERO, texto);
    }

    public static boolean validarEnteroPositivo(String texto) {
        return coincide(ENTERO_POSITIVO, texto);
    }

    public static boolean validarDecimal(String texto) {
        return coincide(DECIMAL, texto);
    }

    public static boolean validarHora(String texto) {
        return coincide(HORA, texto);
    }

    public static boolean validarFecha(String texto) {
        return coincide(FECHA, texto);
    }

    public static boolean validarDia(String texto) {
        return coincide(DIA_SEMANA, texto);
    }

    public static boolean validarListaDias(String texto) {
        return coincide(LISTA_DIAS, texto);
    }

    public static boolean validarPolaridad(String texto) {
        return coincide(POLARIDAD, texto);
    }

    public static boolean validarRol(String texto) {
        return coincide(ROL, texto);
    }

    public static boolean validarSiNo(String texto) {
        return coincide(SI_NO, texto);
    }
}
