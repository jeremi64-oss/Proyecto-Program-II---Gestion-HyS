package ec.edu.uce.sghs.gui;

import ec.edu.uce.sghs.dominio.*;
import ec.edu.uce.sghs.util.Validador;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

/**
 * Menu simple por consola con CRUD de usuarios, habitos, rutinas de sueno,
 * metas de sueno, registros de sueno y catalogo de habitos.
 */
public class MenuPrincipal {

    private static final Scanner scanner = new Scanner(System.in);
    private static GestorSeguimiento gestor;

    public static void iniciarSistema() {
        gestor = new GestorSeguimiento(new CatalogoHabitos(1L, "Bienestar estudiantil", "1.0"));
        gestor.agregarUsuario(new Usuario(1L, "Admin UCE", "admin@uce.edu.ec", hash("admin1234"), true, 0, false,
                new Rol(1L, "ADMINISTRADOR", "Administrador del sistema")));

        boolean salir = false;
        while (!salir) {
            int opcion = leerOpcion("MENU PRINCIPAL", "Usuarios", "Habitos", "Rutinas de sueno", "Metas de sueno",
                    "Registros de sueno", "Catalogo de habitos");
            switch (opcion) {
                case 1: menuUsuarios(); break;
                case 2: menuHabitos(); break;
                case 3: menuRutinas(); break;
                case 4: menuMetas(); break;
                case 5: menuRegistrosSueno(); break;
                case 6: menuCatalogo(); break;
                default: salir = true;
            }
        }
        System.out.println("Hasta pronto.");
    }

    // ------------------------------------------------------------ entrada de datos

    private static int leerOpcion(String titulo, String... opciones) {
        System.out.println("\n--- " + titulo + " ---");
        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ". " + opciones[i]);
        }
        System.out.println("0. Volver / Salir");
        while (true) {
            System.out.print("Opcion: ");
            String texto = scanner.nextLine();
            if (Validador.validarEntero(texto)) {
                int opcion = Integer.parseInt(texto.strip());
                if (opcion >= 0 && opcion <= opciones.length) {
                    return opcion;
                }
            }
            System.out.println("[ERROR] Opcion no valida.");
        }
    }

    private static int menuCrud(String entidad) {
        return leerOpcion(entidad, "Crear", "Consultar", "Editar", "Eliminar", "Listar");
    }

    private static String leerNombre(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine();
            if (Validador.validarNombre(texto)) {
                return texto.strip();
            }
            System.out.println("[ERROR] Use 2 a 50 letras, numeros o espacios.");
        }
    }

    private static String leerTextoLetras(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine();
            if (Validador.validarTextoGeneral(texto)) {
                return texto.strip();
            }
            System.out.println("[ERROR] Solo se permiten letras y espacios.");
        }
    }

    private static String leerCorreo() {
        while (true) {
            System.out.print("Correo institucional (@uce.edu.ec): ");
            String texto = scanner.nextLine();
            if (Validador.validarCorreo(texto)) {
                return texto.strip();
            }
            System.out.println("[ERROR] Correo no valido.");
        }
    }

    private static String leerPassword() {
        while (true) {
            System.out.print("Contrasena (minimo 8, letras y numeros): ");
            String texto = scanner.nextLine();
            if (Validador.validarPassword(texto)) {
                return texto;
            }
            System.out.println("[ERROR] Contrasena no valida.");
        }
    }

    private static String leerRol() {
        while (true) {
            System.out.print("Rol (ESTUDIANTE / ADMINISTRADOR): ");
            String texto = scanner.nextLine();
            if (Validador.validarRol(texto)) {
                return texto.strip().toUpperCase();
            }
            System.out.println("[ERROR] Rol no valido.");
        }
    }

    private static long leerId(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine();
            if (Validador.validarEnteroPositivo(texto)) {
                return Long.parseLong(texto.strip());
            }
            System.out.println("[ERROR] Ingrese un numero entero positivo.");
        }
    }

    private static int leerEnteroPositivo(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine();
            if (Validador.validarEnteroPositivo(texto) && texto.strip().length() < 9) {
                return Integer.parseInt(texto.strip());
            }
            System.out.println("[ERROR] Ingrese un entero mayor que cero.");
        }
    }

    private static double leerDecimal(String mensaje, double minimo, double maximo) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine();
            if (Validador.validarDecimal(texto)) {
                double valor = Double.parseDouble(texto.strip().replace(',', '.'));
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }
            }
            System.out.println("[ERROR] Ingrese un numero entre " + minimo + " y " + maximo + ".");
        }
    }

    private static LocalTime leerHora(String mensaje) {
        while (true) {
            System.out.print(mensaje + " (HH:mm): ");
            String texto = scanner.nextLine();
            if (Validador.validarHora(texto)) {
                return LocalTime.parse(texto.strip());
            }
            System.out.println("[ERROR] Hora no valida.");
        }
    }

    private static LocalDate leerFecha(String mensaje) {
        while (true) {
            System.out.print(mensaje + " (aaaa-mm-dd): ");
            String texto = scanner.nextLine();
            if (Validador.validarFecha(texto)) {
                try {
                    return LocalDate.parse(texto.strip());
                } catch (java.time.DateTimeException e) {
                    System.out.println("[ERROR] Esa fecha no existe.");
                    continue;
                }
            }
            System.out.println("[ERROR] Fecha no valida.");
        }
    }

    private static String leerPolaridad() {
        while (true) {
            System.out.print("Polaridad (INCORPORAR / EVITAR): ");
            String texto = scanner.nextLine();
            if (Validador.validarPolaridad(texto)) {
                return texto.strip().toUpperCase();
            }
            System.out.println("[ERROR] Polaridad no valida.");
        }
    }

    private static String[] leerDias(String mensaje) {
        while (true) {
            System.out.print(mensaje + " (ej. LUNES,MIERCOLES): ");
            String texto = scanner.nextLine();
            if (Validador.validarListaDias(texto)) {
                String[] dias = texto.strip().toUpperCase().split("\\s*,\\s*");
                return dias;
            }
            System.out.println("[ERROR] Lista de dias no valida.");
        }
    }

    private static boolean leerSiNo(String mensaje) {
        while (true) {
            System.out.print(mensaje + " (s/n): ");
            String texto = scanner.nextLine();
            if (Validador.validarSiNo(texto)) {
                return texto.strip().equalsIgnoreCase("s");
            }
            System.out.println("[ERROR] Responda s o n.");
        }
    }

    private static String hash(String clave) {
        try {
            byte[] bytes = MessageDigest.getInstance("SHA-256").digest(clave.getBytes());
            return String.format("%064x", new BigInteger(1, bytes));
        } catch (java.security.NoSuchAlgorithmException e) {
            return clave;
        }
    }

    private static Usuario pedirUsuario() {
        Usuario usuario = gestor.consultarUsuario(leerId("ID del usuario: "));
        if (usuario == null) {
            System.out.println("[ERROR] No existe un usuario con ese ID.");
        }
        return usuario;
    }

    private static void resultado(boolean exito, String mensajeError) {
        System.out.println(exito ? "[OK] Operacion realizada." : "[ERROR] " + mensajeError);
    }

    // ------------------------------------------------------------ usuarios

    private static void menuUsuarios() {
        int opcion;
        while ((opcion = menuCrud("USUARIOS")) != 0) {
            switch (opcion) {
                case 1:
                    long id = gestor.siguienteIdUsuario();
                    String nombre = leerTextoLetras("Nombre: ");
                    String correo = leerCorreo();
                    String clave = leerPassword();
                    String rol = leerRol();
                    Usuario nuevo = new Usuario(id, nombre, correo, hash(clave), true, 0, false, new Rol(id, rol, "Rol " + rol));
                    resultado(gestor.agregarUsuario(nuevo), "Correo duplicado o lista llena.");
                    break;
                case 2:
                    Usuario consultado = pedirUsuario();
                    if (consultado != null) {
                        System.out.println(consultado);
                    }
                    break;
                case 3:
                    Usuario actual = pedirUsuario();
                    if (actual != null) {
                        String nuevoNombre = leerTextoLetras("Nuevo nombre: ");
                        String nuevoCorreo = leerCorreo();
                        Usuario candidato = new Usuario(actual.getIdUsuario(), nuevoNombre, nuevoCorreo, "", true, 0, false, null);
                        if (gestor.existeDuplicadoUsuario(candidato, actual.getIdUsuario())) {
                            System.out.println("[ERROR] Ya existe otro usuario con ese correo.");
                        } else {
                            actual.actualizarPerfil(candidato);
                            System.out.println("[OK] Perfil actualizado.");
                        }
                    }
                    break;
                case 4:
                    resultado(gestor.eliminarUsuario(leerId("ID del usuario a eliminar: ")), "No existe ese usuario.");
                    break;
                case 5:
                    Usuario[] lista = gestor.getUsuarios();
                    for (int i = 0; i < lista.length; i++) {
                        System.out.println(lista[i]);
                    }
                    break;
                default:
                    break;
            }
        }
    }

    // ------------------------------------------------------------ habitos

    private static Habito construirHabito(long id) {
        int tipo = leerOpcion("TIPO DE HABITO", "Estudio", "Higiene", "Alimenticio", "Recreativo");
        if (tipo == 0) {
            return null;
        }
        return construirHabito(id, tipo);
    }

    private static Habito construirHabito(long id, int tipo) {
        String nombre = leerNombre("Nombre del habito: ");
        String descripcion = leerNombre("Descripcion: ");
        String polaridad = leerPolaridad();
        String[] dias = leerDias("Dias de la semana");
        switch (tipo) {
            case 1:
                return new HabitoEstudio(id, nombre, descripcion, polaridad, dias, 0, true, leerNombre("Asignatura: "),
                        leerEnteroPositivo("Minutos de estudio por sesion: "), leerEnteroPositivo("Minutos de descanso: "));
            case 2:
                return new HabitoHigiene(id, nombre, descripcion, polaridad, dias, 0, true, leerNombre("Zona de cuidado: "),
                        leerEnteroPositivo("Veces al dia: "), leerEnteroPositivo("Duracion en minutos: "));
            case 3:
                return new HabitoAlimenticio(id, nombre, descripcion, polaridad, dias, 0, true, leerNombre("Tipo de comida: "),
                        leerEnteroPositivo("Porciones objetivo: "), leerHora("Hora de la comida"));
            default:
                return new HabitoRecreativo(id, nombre, descripcion, polaridad, dias, 0, true, leerNombre("Tipo de actividad: "),
                        leerEnteroPositivo("Duracion objetivo en minutos: "), leerSiNo("Requiere compania?"));
        }
    }

    private static int tipoDe(Habito habito) {
        if (habito instanceof HabitoEstudio) {
            return 1;
        } else if (habito instanceof HabitoHigiene) {
            return 2;
        } else if (habito instanceof HabitoAlimenticio) {
            return 3;
        }
        return 4;
    }

    /** Copia los datos de "nuevo" sobre "actual" conservando sus registros y metas. */
    private static void aplicarCambios(Habito actual, Habito nuevo) {
        actual.editarHabito(nuevo);
        actual.setDiasSemana(nuevo.getDiasSemana());
        if (actual instanceof HabitoEstudio) {
            ((HabitoEstudio) actual).configurarSesion((HabitoEstudio) nuevo);
        } else if (actual instanceof HabitoHigiene) {
            ((HabitoHigiene) actual).actualizarRutina((HabitoHigiene) nuevo);
        } else if (actual instanceof HabitoAlimenticio) {
            ((HabitoAlimenticio) actual).configurarComida((HabitoAlimenticio) nuevo);
        } else {
            ((HabitoRecreativo) actual).configurarActividad((HabitoRecreativo) nuevo);
        }
    }

    private static void menuHabitos() {
        int opcion;
        while ((opcion = leerOpcion("HABITOS", "Crear", "Consultar", "Editar", "Eliminar", "Listar", "Registrar cumplimiento")) != 0) {
            Usuario usuario = pedirUsuario();
            if (usuario == null) {
                continue;
            }
            switch (opcion) {
                case 1:
                    Habito nuevo = construirHabito(usuario.siguienteIdHabito());
                    if (nuevo != null) {
                        resultado(usuario.agregarHabito(nuevo), "Habito duplicado (mismo ID o nombre) o lista llena.");
                    }
                    break;
                case 2:
                    Habito consultado = usuario.consultarHabito(leerId("ID del habito: "));
                    System.out.println(consultado == null ? "[ERROR] No existe ese habito." : consultado.toString());
                    break;
                case 3:
                    Habito actual = usuario.consultarHabito(leerId("ID del habito a editar: "));
                    if (actual == null) {
                        System.out.println("[ERROR] No existe ese habito.");
                        break;
                    }
                    Habito datos = construirHabito(actual.getIdHabito(), tipoDe(actual));
                    if (usuario.existeDuplicadoHabito(datos, actual.getIdHabito())) {
                        System.out.println("[ERROR] Ya existe otro habito con ese nombre.");
                    } else {
                        aplicarCambios(actual, datos);
                        System.out.println("[OK] Habito actualizado.");
                    }
                    break;
                case 4:
                    resultado(usuario.eliminarHabito(leerId("ID del habito a eliminar: ")), "No existe ese habito.");
                    break;
                case 5:
                    Habito[] lista = usuario.getHabitos();
                    for (int i = 0; i < lista.length; i++) {
                        System.out.println(lista[i]);
                    }
                    break;
                default:
                    Habito objetivo = usuario.consultarHabito(leerId("ID del habito: "));
                    if (objetivo == null) {
                        System.out.println("[ERROR] No existe ese habito.");
                    } else {
                        LocalDate fecha = leerFecha("Fecha");
                        resultado(objetivo.registrarCumplimiento(fecha, leerSiNo("Cumplido?")), "Ya hay un registro para esa fecha.");
                    }
                    break;
            }
        }
    }

    // ------------------------------------------------------------ rutinas de sueno

    private static RutinaSueno construirRutina(long id) {
        String nombre = leerNombre("Nombre de la rutina: ");
        String[] dias = leerDias("Dias de inicio");
        LocalTime acostarse = leerHora("Hora de acostarse");
        LocalTime despertar = leerHora("Hora de despertar");
        boolean diaSiguiente = leerSiNo("Despierta al dia siguiente?");
        double horas = leerDecimal("Duracion en horas (4-12): ", 4, 12);
        return new RutinaSueno(id, nombre, dias, acostarse, despertar, diaSiguiente, horas, null);
    }

    private static void menuRutinas() {
        int opcion;
        while ((opcion = menuCrud("RUTINAS DE SUENO")) != 0) {
            Usuario usuario = pedirUsuario();
            if (usuario == null) {
                continue;
            }
            switch (opcion) {
                case 1:
                    resultado(usuario.agregarRutina(construirRutina(usuario.siguienteIdRutina())), "Rutina duplicada o lista llena.");
                    break;
                case 2:
                    RutinaSueno consultada = usuario.consultarRutina(leerId("ID de la rutina: "));
                    System.out.println(consultada == null ? "[ERROR] No existe esa rutina." : consultada.toString());
                    break;
                case 3:
                    RutinaSueno actual = usuario.consultarRutina(leerId("ID de la rutina a editar: "));
                    if (actual == null) {
                        System.out.println("[ERROR] No existe esa rutina.");
                    } else {
                        RutinaSueno nueva = construirRutina(actual.getIdRutina());
                        nueva.setMetaSueno(actual.getMetaSueno());
                        resultado(usuario.editarRutina(nueva), "Rutina duplicada.");
                    }
                    break;
                case 4:
                    resultado(usuario.eliminarRutina(leerId("ID de la rutina a eliminar: ")), "No existe esa rutina.");
                    break;
                default:
                    RutinaSueno[] lista = usuario.getRutinas();
                    for (int i = 0; i < lista.length; i++) {
                        System.out.println(lista[i]);
                    }
                    break;
            }
        }
    }

    // ------------------------------------------------------------ metas de sueno

    private static MetaSueno construirMeta(long id) {
        String descripcion = leerNombre("Descripcion de la meta: ");
        double horas = leerDecimal("Horas de sueno objetivo (4-12): ", 4, 12);
        LocalDate inicio = leerFecha("Fecha de inicio");
        LocalDate fin = leerFecha("Fecha de fin");
        while (fin.isBefore(inicio)) {
            System.out.println("[ERROR] La fecha de fin no puede ser anterior al inicio.");
            fin = leerFecha("Fecha de fin");
        }
        LocalTime dormir = leerHora("Hora objetivo de dormir");
        LocalTime despertar = leerHora("Hora objetivo de despertar");
        return new MetaSueno(id, descripcion, horas, "horas", inicio, fin, dormir, despertar, horas);
    }

    private static void menuMetas() {
        int opcion;
        while ((opcion = menuCrud("METAS DE SUENO")) != 0) {
            Usuario usuario = pedirUsuario();
            if (usuario == null) {
                continue;
            }
            switch (opcion) {
                case 1:
                    resultado(usuario.agregarMetaSueno(construirMeta(usuario.siguienteIdMetaSueno())), "Meta duplicada o lista llena.");
                    break;
                case 2:
                    MetaSueno consultada = usuario.consultarMetaSueno(leerId("ID de la meta: "));
                    System.out.println(consultada == null ? "[ERROR] No existe esa meta." : consultada.toString());
                    break;
                case 3:
                    MetaSueno actual = usuario.consultarMetaSueno(leerId("ID de la meta a editar: "));
                    if (actual == null) {
                        System.out.println("[ERROR] No existe esa meta.");
                    } else {
                        resultado(usuario.editarMetaSueno(construirMeta(actual.getIdMeta())), "Meta duplicada.");
                    }
                    break;
                case 4:
                    resultado(usuario.eliminarMetaSueno(leerId("ID de la meta a eliminar: ")), "No existe esa meta.");
                    break;
                default:
                    MetaSueno[] lista = usuario.getMetasSueno();
                    for (int i = 0; i < lista.length; i++) {
                        System.out.println(lista[i]);
                    }
                    break;
            }
        }
    }

    // ------------------------------------------------------------ registros de sueno

    private static void menuRegistrosSueno() {
        int opcion;
        while ((opcion = menuCrud("REGISTROS DE SUENO")) != 0) {
            Usuario usuario = pedirUsuario();
            if (usuario == null) {
                continue;
            }
            switch (opcion) {
                case 1:
                    LocalDate fecha = leerFecha("Fecha");
                    LocalTime dormir = leerHora("Hora en que se acosto");
                    LocalTime despertar = leerHora("Hora en que desperto");
                    resultado(gestor.registrarSueno(usuario, fecha, dormir, despertar), "Ya existe un registro para esa fecha.");
                    break;
                case 2:
                    RegistroSueno consultado = usuario.consultarRegistroSueno(leerId("ID del registro: "));
                    System.out.println(consultado == null ? "[ERROR] No existe ese registro." : consultado.toString());
                    break;
                case 3:
                    RegistroSueno actual = usuario.consultarRegistroSueno(leerId("ID del registro a editar: "));
                    if (actual == null) {
                        System.out.println("[ERROR] No existe ese registro.");
                    } else {
                        LocalDate nuevaFecha = leerFecha("Fecha");
                        LocalTime nuevoDormir = leerHora("Hora en que se acosto");
                        LocalTime nuevoDespertar = leerHora("Hora en que desperto");
                        RegistroSueno nuevo = new RegistroSueno(actual.getIdRegistro(), nuevaFecha, nuevoDormir, nuevoDespertar,
                                RegistroSueno.calcularHoras(nuevoDormir, nuevoDespertar));
                        resultado(usuario.editarRegistroSueno(nuevo), "Ya existe un registro para esa fecha.");
                    }
                    break;
                case 4:
                    resultado(usuario.eliminarRegistroSueno(leerId("ID del registro a eliminar: ")), "No existe ese registro.");
                    break;
                default:
                    RegistroSueno[] lista = usuario.getRegistrosSueno();
                    for (int i = 0; i < lista.length; i++) {
                        System.out.println(lista[i]);
                    }
                    break;
            }
        }
    }

    // ------------------------------------------------------------ catalogo

    private static void menuCatalogo() {
        CatalogoHabitos catalogo = gestor.getCatalogo();
        int opcion;
        while ((opcion = leerOpcion("CATALOGO DE HABITOS", "Crear plantilla", "Consultar", "Editar", "Eliminar", "Listar",
                "Listar por tipo")) != 0) {
            switch (opcion) {
                case 1:
                    Habito nueva = construirHabito(catalogo.siguienteIdPlantilla());
                    if (nueva != null) {
                        resultado(catalogo.agregarPlantilla(nueva), "Plantilla duplicada (mismo ID o nombre) o lista llena.");
                    }
                    break;
                case 2:
                    Habito consultada = catalogo.consultarPlantilla(leerId("ID de la plantilla: "));
                    System.out.println(consultada == null ? "[ERROR] No existe esa plantilla." : consultada.toString());
                    break;
                case 3:
                    Habito actual = catalogo.consultarPlantilla(leerId("ID de la plantilla a editar: "));
                    if (actual == null) {
                        System.out.println("[ERROR] No existe esa plantilla.");
                    } else {
                        Habito datos = construirHabito(actual.getIdHabito(), tipoDe(actual));
                        resultado(catalogo.editarPlantilla(datos), "Ya existe otra plantilla con ese nombre.");
                    }
                    break;
                case 4:
                    resultado(catalogo.eliminarPlantilla(leerId("ID de la plantilla a eliminar: ")), "No existe esa plantilla.");
                    break;
                case 5:
                    Habito[] lista = catalogo.getPlantillas();
                    for (int i = 0; i < lista.length; i++) {
                        System.out.println(lista[i]);
                    }
                    break;
                default:
                    int tipo = leerOpcion("TIPO", "Estudio", "Higiene", "Alimenticio", "Recreativo");
                    String[] nombres = {"", "Estudio", "Higiene", "Alimenticio", "Recreativo"};
                    if (tipo != 0) {
                        Habito[] filtradas = catalogo.listarPorTipo(nombres[tipo]);
                        for (int i = 0; i < filtradas.length; i++) {
                            System.out.println(filtradas[i]);
                        }
                    }
                    break;
            }
        }
    }
}
