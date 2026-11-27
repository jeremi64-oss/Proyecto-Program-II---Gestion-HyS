package ec.edu.uce.sghs.dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Objects;

public class Usuario {

    private Long idUsuario;
    private String nombre;
    private String correo;
    private String passwordHash;
    private boolean activo;
    private int intentosFallidos;
    private boolean bloqueado;
    private Rol rol;
    private Habito[] habitos = new Habito[50];
    private int totalHabitos;
    private CronogramaSemanal[] cronogramas = new CronogramaSemanal[20];
    private int totalCronogramas;
    private MetaSueno[] metasSueno = new MetaSueno[10];
    private int totalMetasSueno;
    private RutinaSueno[] rutinas = new RutinaSueno[10];
    private int totalRutinas;
    private RegistroSueno[] registrosSueno = new RegistroSueno[366];
    private int totalRegistrosSueno;

    // Constructor sin argumentos: valores por defecto
    public Usuario() {
        this(0L, "", "", "", true, 0, false, null);
    }

    // Constructor con argumentos
    public Usuario(Long idUsuario, String nombre, String correo, String passwordHash, boolean activo, int intentosFallidos, boolean bloqueado, Rol rol) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.correo = correo;
        this.passwordHash = passwordHash;
        this.activo = activo;
        this.intentosFallidos = intentosFallidos;
        this.bloqueado = bloqueado;
        this.rol = rol;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public int getIntentosFallidos() {
        return intentosFallidos;
    }

    public void setIntentosFallidos(int intentosFallidos) {
        this.intentosFallidos = intentosFallidos;
    }

    public boolean isBloqueado() {
        return bloqueado;
    }

    public void setBloqueado(boolean bloqueado) {
        this.bloqueado = bloqueado;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }


    // ---- Relacion uno a muchos con arreglo: habitos ----
    public Habito[] getHabitos() {
        return Arrays.copyOf(habitos, totalHabitos);
    }

    public int getTotalHabitos() {
        return totalHabitos;
    }

    public boolean agregarHabito(Habito x) {
        if (x == null || totalHabitos == habitos.length) {
            return false;
        }
        for (int i = 0; i < totalHabitos; i++) {
            if (esDuplicadoHabito(habitos[i], x)) {
                return false;
            }
        }
        habitos[totalHabitos++] = x;
        return true;
    }

    public Habito consultarHabito(Long id) {
        int posicion = indiceHabito(id);
        return posicion < 0 ? null : habitos[posicion];
    }

    public boolean editarHabito(Habito datos) {
        if (datos == null) {
            return false;
        }
        int posicion = indiceHabito(datos.getIdHabito());
        if (posicion < 0) {
            return false;
        }
        if (existeDuplicadoHabito(datos, datos.getIdHabito())) {
            return false;
        }
        habitos[posicion] = datos;
        return true;
    }

    public boolean existeDuplicadoHabito(Habito candidato, Long idExcluir) {
        for (int i = 0; i < totalHabitos; i++) {
            if (!habitos[i].getIdHabito().equals(idExcluir) && esDuplicadoHabito(habitos[i], candidato)) {
                return true;
            }
        }
        return false;
    }

    public boolean eliminarHabito(Long id) {
        int posicion = indiceHabito(id);
        if (posicion < 0) {
            return false;
        }
        for (int i = posicion; i < totalHabitos - 1; i++) {
            habitos[i] = habitos[i + 1];
        }
        habitos[--totalHabitos] = null;
        return true;
    }

    public boolean eliminarHabito(Habito x) {
        return x != null && eliminarHabito(x.getIdHabito());
    }

    public long siguienteIdHabito() {
        long maximo = 0;
        for (int i = 0; i < totalHabitos; i++) {
            Long actual = habitos[i].getIdHabito();
            if (actual != null && actual > maximo) {
                maximo = actual;
            }
        }
        return maximo + 1;
    }

    private int indiceHabito(Long id) {
        for (int i = 0; i < totalHabitos; i++) {
            if (habitos[i].getIdHabito().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    private boolean esDuplicadoHabito(Habito a, Habito b) {
        return a.equals(b) || (a.getNombre() != null && a.getNombre().equalsIgnoreCase(b.getNombre()));
    }


    // ---- Relacion uno a muchos con arreglo: cronogramas ----
    public CronogramaSemanal[] getCronogramas() {
        return Arrays.copyOf(cronogramas, totalCronogramas);
    }

    public int getTotalCronogramas() {
        return totalCronogramas;
    }

    public boolean agregarCronograma(CronogramaSemanal x) {
        if (x == null || totalCronogramas == cronogramas.length) {
            return false;
        }
        for (int i = 0; i < totalCronogramas; i++) {
            if (esDuplicadoCronograma(cronogramas[i], x)) {
                return false;
            }
        }
        cronogramas[totalCronogramas++] = x;
        return true;
    }

    public CronogramaSemanal consultarCronograma(Long id) {
        int posicion = indiceCronograma(id);
        return posicion < 0 ? null : cronogramas[posicion];
    }

    public boolean editarCronograma(CronogramaSemanal datos) {
        if (datos == null) {
            return false;
        }
        int posicion = indiceCronograma(datos.getIdCronograma());
        if (posicion < 0) {
            return false;
        }
        if (existeDuplicadoCronograma(datos, datos.getIdCronograma())) {
            return false;
        }
        cronogramas[posicion] = datos;
        return true;
    }

    public boolean existeDuplicadoCronograma(CronogramaSemanal candidato, Long idExcluir) {
        for (int i = 0; i < totalCronogramas; i++) {
            if (!cronogramas[i].getIdCronograma().equals(idExcluir) && esDuplicadoCronograma(cronogramas[i], candidato)) {
                return true;
            }
        }
        return false;
    }

    public boolean eliminarCronograma(Long id) {
        int posicion = indiceCronograma(id);
        if (posicion < 0) {
            return false;
        }
        for (int i = posicion; i < totalCronogramas - 1; i++) {
            cronogramas[i] = cronogramas[i + 1];
        }
        cronogramas[--totalCronogramas] = null;
        return true;
    }

    public boolean eliminarCronograma(CronogramaSemanal x) {
        return x != null && eliminarCronograma(x.getIdCronograma());
    }

    public long siguienteIdCronograma() {
        long maximo = 0;
        for (int i = 0; i < totalCronogramas; i++) {
            Long actual = cronogramas[i].getIdCronograma();
            if (actual != null && actual > maximo) {
                maximo = actual;
            }
        }
        return maximo + 1;
    }

    private int indiceCronograma(Long id) {
        for (int i = 0; i < totalCronogramas; i++) {
            if (cronogramas[i].getIdCronograma().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    private boolean esDuplicadoCronograma(CronogramaSemanal a, CronogramaSemanal b) {
        return a.equals(b);
    }


    // ---- Relacion uno a muchos con arreglo: metasSueno ----
    public MetaSueno[] getMetasSueno() {
        return Arrays.copyOf(metasSueno, totalMetasSueno);
    }

    public int getTotalMetasSueno() {
        return totalMetasSueno;
    }

    public boolean agregarMetaSueno(MetaSueno x) {
        if (x == null || totalMetasSueno == metasSueno.length) {
            return false;
        }
        for (int i = 0; i < totalMetasSueno; i++) {
            if (esDuplicadoMetaSueno(metasSueno[i], x)) {
                return false;
            }
        }
        metasSueno[totalMetasSueno++] = x;
        return true;
    }

    public MetaSueno consultarMetaSueno(Long id) {
        int posicion = indiceMetaSueno(id);
        return posicion < 0 ? null : metasSueno[posicion];
    }

    public boolean editarMetaSueno(MetaSueno datos) {
        if (datos == null) {
            return false;
        }
        int posicion = indiceMetaSueno(datos.getIdMeta());
        if (posicion < 0) {
            return false;
        }
        if (existeDuplicadoMetaSueno(datos, datos.getIdMeta())) {
            return false;
        }
        metasSueno[posicion] = datos;
        return true;
    }

    public boolean existeDuplicadoMetaSueno(MetaSueno candidato, Long idExcluir) {
        for (int i = 0; i < totalMetasSueno; i++) {
            if (!metasSueno[i].getIdMeta().equals(idExcluir) && esDuplicadoMetaSueno(metasSueno[i], candidato)) {
                return true;
            }
        }
        return false;
    }

    public boolean eliminarMetaSueno(Long id) {
        int posicion = indiceMetaSueno(id);
        if (posicion < 0) {
            return false;
        }
        for (int i = posicion; i < totalMetasSueno - 1; i++) {
            metasSueno[i] = metasSueno[i + 1];
        }
        metasSueno[--totalMetasSueno] = null;
        return true;
    }

    public boolean eliminarMetaSueno(MetaSueno x) {
        return x != null && eliminarMetaSueno(x.getIdMeta());
    }

    public long siguienteIdMetaSueno() {
        long maximo = 0;
        for (int i = 0; i < totalMetasSueno; i++) {
            Long actual = metasSueno[i].getIdMeta();
            if (actual != null && actual > maximo) {
                maximo = actual;
            }
        }
        return maximo + 1;
    }

    private int indiceMetaSueno(Long id) {
        for (int i = 0; i < totalMetasSueno; i++) {
            if (metasSueno[i].getIdMeta().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    private boolean esDuplicadoMetaSueno(MetaSueno a, MetaSueno b) {
        return a.equals(b);
    }


    // ---- Relacion uno a muchos con arreglo: rutinas ----
    public RutinaSueno[] getRutinas() {
        return Arrays.copyOf(rutinas, totalRutinas);
    }

    public int getTotalRutinas() {
        return totalRutinas;
    }

    public boolean agregarRutina(RutinaSueno x) {
        if (x == null || totalRutinas == rutinas.length) {
            return false;
        }
        for (int i = 0; i < totalRutinas; i++) {
            if (esDuplicadoRutina(rutinas[i], x)) {
                return false;
            }
        }
        rutinas[totalRutinas++] = x;
        return true;
    }

    public RutinaSueno consultarRutina(Long id) {
        int posicion = indiceRutina(id);
        return posicion < 0 ? null : rutinas[posicion];
    }

    public boolean editarRutina(RutinaSueno datos) {
        if (datos == null) {
            return false;
        }
        int posicion = indiceRutina(datos.getIdRutina());
        if (posicion < 0) {
            return false;
        }
        if (existeDuplicadoRutina(datos, datos.getIdRutina())) {
            return false;
        }
        rutinas[posicion] = datos;
        return true;
    }

    public boolean existeDuplicadoRutina(RutinaSueno candidato, Long idExcluir) {
        for (int i = 0; i < totalRutinas; i++) {
            if (!rutinas[i].getIdRutina().equals(idExcluir) && esDuplicadoRutina(rutinas[i], candidato)) {
                return true;
            }
        }
        return false;
    }

    public boolean eliminarRutina(Long id) {
        int posicion = indiceRutina(id);
        if (posicion < 0) {
            return false;
        }
        for (int i = posicion; i < totalRutinas - 1; i++) {
            rutinas[i] = rutinas[i + 1];
        }
        rutinas[--totalRutinas] = null;
        return true;
    }

    public boolean eliminarRutina(RutinaSueno x) {
        return x != null && eliminarRutina(x.getIdRutina());
    }

    public long siguienteIdRutina() {
        long maximo = 0;
        for (int i = 0; i < totalRutinas; i++) {
            Long actual = rutinas[i].getIdRutina();
            if (actual != null && actual > maximo) {
                maximo = actual;
            }
        }
        return maximo + 1;
    }

    private int indiceRutina(Long id) {
        for (int i = 0; i < totalRutinas; i++) {
            if (rutinas[i].getIdRutina().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    private boolean esDuplicadoRutina(RutinaSueno a, RutinaSueno b) {
        return a.equals(b);
    }


    // ---- Relacion uno a muchos con arreglo: registrosSueno ----
    public RegistroSueno[] getRegistrosSueno() {
        return Arrays.copyOf(registrosSueno, totalRegistrosSueno);
    }

    public int getTotalRegistrosSueno() {
        return totalRegistrosSueno;
    }

    public boolean agregarRegistroSueno(RegistroSueno x) {
        if (x == null || totalRegistrosSueno == registrosSueno.length) {
            return false;
        }
        for (int i = 0; i < totalRegistrosSueno; i++) {
            if (esDuplicadoRegistroSueno(registrosSueno[i], x)) {
                return false;
            }
        }
        registrosSueno[totalRegistrosSueno++] = x;
        return true;
    }

    public RegistroSueno consultarRegistroSueno(Long id) {
        int posicion = indiceRegistroSueno(id);
        return posicion < 0 ? null : registrosSueno[posicion];
    }

    public boolean editarRegistroSueno(RegistroSueno datos) {
        if (datos == null) {
            return false;
        }
        int posicion = indiceRegistroSueno(datos.getIdRegistro());
        if (posicion < 0) {
            return false;
        }
        if (existeDuplicadoRegistroSueno(datos, datos.getIdRegistro())) {
            return false;
        }
        registrosSueno[posicion] = datos;
        return true;
    }

    public boolean existeDuplicadoRegistroSueno(RegistroSueno candidato, Long idExcluir) {
        for (int i = 0; i < totalRegistrosSueno; i++) {
            if (!registrosSueno[i].getIdRegistro().equals(idExcluir) && esDuplicadoRegistroSueno(registrosSueno[i], candidato)) {
                return true;
            }
        }
        return false;
    }

    public boolean eliminarRegistroSueno(Long id) {
        int posicion = indiceRegistroSueno(id);
        if (posicion < 0) {
            return false;
        }
        for (int i = posicion; i < totalRegistrosSueno - 1; i++) {
            registrosSueno[i] = registrosSueno[i + 1];
        }
        registrosSueno[--totalRegistrosSueno] = null;
        return true;
    }

    public boolean eliminarRegistroSueno(RegistroSueno x) {
        return x != null && eliminarRegistroSueno(x.getIdRegistro());
    }

    public long siguienteIdRegistroSueno() {
        long maximo = 0;
        for (int i = 0; i < totalRegistrosSueno; i++) {
            Long actual = registrosSueno[i].getIdRegistro();
            if (actual != null && actual > maximo) {
                maximo = actual;
            }
        }
        return maximo + 1;
    }

    private int indiceRegistroSueno(Long id) {
        for (int i = 0; i < totalRegistrosSueno; i++) {
            if (registrosSueno[i].getIdRegistro().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    private boolean esDuplicadoRegistroSueno(RegistroSueno a, RegistroSueno b) {
        return a.equals(b) || a.getFecha().equals(b.getFecha());
    }


    public boolean tieneRol(String tipo) {
        return rol != null && rol.getTipo() != null && rol.getTipo().equalsIgnoreCase(tipo);
    }

    public void actualizarPerfil(String nombre, String correo) {
        this.nombre = nombre;
        this.correo = correo;
    }

    public void actualizarPerfil(Usuario datos) {
        actualizarPerfil(datos.getNombre(), datos.getCorreo());
    }

    protected String atributos() {
        return "idUsuario=" + idUsuario + ", " + "nombre='" + nombre + "'" + ", " + "correo='" + correo + "'" + ", " + "passwordHash='" + passwordHash + "'" + ", " + "activo=" + activo + ", " + "intentosFallidos=" + intentosFallidos + ", " + "bloqueado=" + bloqueado + ", " + "rol=" + (rol == null ? null : rol.getTipo()) + ", " + "totalHabitos=" + totalHabitos + ", " + "totalCronogramas=" + totalCronogramas + ", " + "totalMetasSueno=" + totalMetasSueno + ", " + "totalRutinas=" + totalRutinas + ", " + "totalRegistrosSueno=" + totalRegistrosSueno;
    }

    @Override
    public String toString() {
        return "Usuario{" + atributos() + "}";
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof Usuario) || getClass() != objeto.getClass()) {
            return false;
        }
        Usuario otro = (Usuario) objeto;
        return correo != null && correo.equalsIgnoreCase(otro.correo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), correo == null ? null : correo.toLowerCase());
    }

}
