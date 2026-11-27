package ec.edu.uce.sghs.dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Objects;

public class Habito {

    protected Long idHabito;
    protected String nombre;
    protected String descripcion;
    protected String polaridad;
    protected String[] diasSemana;
    protected int rachaActual;
    protected boolean activo;
    private RegistroCumplimiento[] registros = new RegistroCumplimiento[366];
    private int totalRegistros;
    private MetaHabito[] metas = new MetaHabito[10];
    private int totalMetas;

    // Constructor sin argumentos: valores por defecto
    public Habito() {
        this(0L, "", "", "INCORPORAR", new String[0], 0, true);
    }

    // Constructor con argumentos
    public Habito(Long idHabito, String nombre, String descripcion, String polaridad, String[] diasSemana, int rachaActual, boolean activo) {
        this.idHabito = idHabito;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.polaridad = polaridad;
        this.diasSemana = diasSemana;
        this.rachaActual = rachaActual;
        this.activo = activo;
    }

    public Long getIdHabito() {
        return idHabito;
    }

    public void setIdHabito(Long idHabito) {
        this.idHabito = idHabito;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPolaridad() {
        return polaridad;
    }

    public void setPolaridad(String polaridad) {
        this.polaridad = polaridad;
    }

    public String[] getDiasSemana() {
        return diasSemana;
    }

    public void setDiasSemana(String[] diasSemana) {
        this.diasSemana = diasSemana;
    }

    public int getRachaActual() {
        return rachaActual;
    }

    public void setRachaActual(int rachaActual) {
        this.rachaActual = rachaActual;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }


    // ---- Relacion uno a muchos con arreglo: registros ----
    public RegistroCumplimiento[] getRegistros() {
        return Arrays.copyOf(registros, totalRegistros);
    }

    public int getTotalRegistros() {
        return totalRegistros;
    }

    public boolean agregarRegistro(RegistroCumplimiento x) {
        if (x == null || totalRegistros == registros.length) {
            return false;
        }
        for (int i = 0; i < totalRegistros; i++) {
            if (esDuplicadoRegistro(registros[i], x)) {
                return false;
            }
        }
        registros[totalRegistros++] = x;
        return true;
    }

    public RegistroCumplimiento consultarRegistro(Long id) {
        int posicion = indiceRegistro(id);
        return posicion < 0 ? null : registros[posicion];
    }

    public boolean editarRegistro(RegistroCumplimiento datos) {
        if (datos == null) {
            return false;
        }
        int posicion = indiceRegistro(datos.getIdRegistro());
        if (posicion < 0) {
            return false;
        }
        if (existeDuplicadoRegistro(datos, datos.getIdRegistro())) {
            return false;
        }
        registros[posicion] = datos;
        return true;
    }

    public boolean existeDuplicadoRegistro(RegistroCumplimiento candidato, Long idExcluir) {
        for (int i = 0; i < totalRegistros; i++) {
            if (!registros[i].getIdRegistro().equals(idExcluir) && esDuplicadoRegistro(registros[i], candidato)) {
                return true;
            }
        }
        return false;
    }

    public boolean eliminarRegistro(Long id) {
        int posicion = indiceRegistro(id);
        if (posicion < 0) {
            return false;
        }
        for (int i = posicion; i < totalRegistros - 1; i++) {
            registros[i] = registros[i + 1];
        }
        registros[--totalRegistros] = null;
        return true;
    }

    public boolean eliminarRegistro(RegistroCumplimiento x) {
        return x != null && eliminarRegistro(x.getIdRegistro());
    }

    public long siguienteIdRegistro() {
        long maximo = 0;
        for (int i = 0; i < totalRegistros; i++) {
            Long actual = registros[i].getIdRegistro();
            if (actual != null && actual > maximo) {
                maximo = actual;
            }
        }
        return maximo + 1;
    }

    private int indiceRegistro(Long id) {
        for (int i = 0; i < totalRegistros; i++) {
            if (registros[i].getIdRegistro().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    private boolean esDuplicadoRegistro(RegistroCumplimiento a, RegistroCumplimiento b) {
        return a.equals(b) || a.getFecha().equals(b.getFecha());
    }


    // ---- Relacion uno a muchos con arreglo: metas ----
    public MetaHabito[] getMetas() {
        return Arrays.copyOf(metas, totalMetas);
    }

    public int getTotalMetas() {
        return totalMetas;
    }

    public boolean agregarMeta(MetaHabito x) {
        if (x == null || totalMetas == metas.length) {
            return false;
        }
        for (int i = 0; i < totalMetas; i++) {
            if (esDuplicadoMeta(metas[i], x)) {
                return false;
            }
        }
        metas[totalMetas++] = x;
        return true;
    }

    public MetaHabito consultarMeta(Long id) {
        int posicion = indiceMeta(id);
        return posicion < 0 ? null : metas[posicion];
    }

    public boolean editarMeta(MetaHabito datos) {
        if (datos == null) {
            return false;
        }
        int posicion = indiceMeta(datos.getIdMeta());
        if (posicion < 0) {
            return false;
        }
        if (existeDuplicadoMeta(datos, datos.getIdMeta())) {
            return false;
        }
        metas[posicion] = datos;
        return true;
    }

    public boolean existeDuplicadoMeta(MetaHabito candidato, Long idExcluir) {
        for (int i = 0; i < totalMetas; i++) {
            if (!metas[i].getIdMeta().equals(idExcluir) && esDuplicadoMeta(metas[i], candidato)) {
                return true;
            }
        }
        return false;
    }

    public boolean eliminarMeta(Long id) {
        int posicion = indiceMeta(id);
        if (posicion < 0) {
            return false;
        }
        for (int i = posicion; i < totalMetas - 1; i++) {
            metas[i] = metas[i + 1];
        }
        metas[--totalMetas] = null;
        return true;
    }

    public boolean eliminarMeta(MetaHabito x) {
        return x != null && eliminarMeta(x.getIdMeta());
    }

    public long siguienteIdMeta() {
        long maximo = 0;
        for (int i = 0; i < totalMetas; i++) {
            Long actual = metas[i].getIdMeta();
            if (actual != null && actual > maximo) {
                maximo = actual;
            }
        }
        return maximo + 1;
    }

    private int indiceMeta(Long id) {
        for (int i = 0; i < totalMetas; i++) {
            if (metas[i].getIdMeta().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    private boolean esDuplicadoMeta(MetaHabito a, MetaHabito b) {
        return a.equals(b);
    }


    public boolean registrarCumplimiento(LocalDate fecha, boolean cumplido) {
        if (fecha == null) {
            return false;
        }
        return agregarRegistro(new RegistroCumplimiento(siguienteIdRegistro(), fecha, cumplido));
    }

    public void editarHabito(String nombre, String descripcion, String polaridad) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.polaridad = polaridad;
    }

    public void editarHabito(Habito datos) {
        editarHabito(datos.getNombre(), datos.getDescripcion(), datos.getPolaridad());
    }

    protected String atributos() {
        return "idHabito=" + idHabito + ", " + "nombre='" + nombre + "'" + ", " + "descripcion='" + descripcion + "'" + ", " + "polaridad='" + polaridad + "'" + ", " + "diasSemana=" + Arrays.toString(diasSemana) + ", " + "rachaActual=" + rachaActual + ", " + "activo=" + activo + ", " + "totalRegistros=" + totalRegistros + ", " + "totalMetas=" + totalMetas;
    }

    @Override
    public String toString() {
        return "Habito{" + atributos() + "}";
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof Habito) || getClass() != objeto.getClass()) {
            return false;
        }
        Habito otro = (Habito) objeto;
        return idHabito != null && idHabito.equals(otro.idHabito);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), idHabito);
    }

}
