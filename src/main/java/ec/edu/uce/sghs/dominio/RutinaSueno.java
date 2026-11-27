package ec.edu.uce.sghs.dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Objects;

public class RutinaSueno {

    private Long idRutina;
    private String nombre;
    private String[] diasInicio;
    private LocalTime horaAcostarse;
    private LocalTime horaDespertar;
    private boolean despertarDiaSiguiente;
    private double duracionHoras;
    private MetaSueno metaSueno;

    // Constructor sin argumentos: valores por defecto
    public RutinaSueno() {
        this(0L, "", new String[0], LocalTime.of(22, 0), LocalTime.of(6, 0), true, 8.0, null);
    }

    // Constructor con argumentos
    public RutinaSueno(Long idRutina, String nombre, String[] diasInicio, LocalTime horaAcostarse, LocalTime horaDespertar, boolean despertarDiaSiguiente, double duracionHoras, MetaSueno metaSueno) {
        this.idRutina = idRutina;
        this.nombre = nombre;
        this.diasInicio = diasInicio;
        this.horaAcostarse = horaAcostarse;
        this.horaDespertar = horaDespertar;
        this.despertarDiaSiguiente = despertarDiaSiguiente;
        this.duracionHoras = duracionHoras;
        this.metaSueno = metaSueno;
    }

    public Long getIdRutina() {
        return idRutina;
    }

    public void setIdRutina(Long idRutina) {
        this.idRutina = idRutina;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String[] getDiasInicio() {
        return diasInicio;
    }

    public void setDiasInicio(String[] diasInicio) {
        this.diasInicio = diasInicio;
    }

    public LocalTime getHoraAcostarse() {
        return horaAcostarse;
    }

    public void setHoraAcostarse(LocalTime horaAcostarse) {
        this.horaAcostarse = horaAcostarse;
    }

    public LocalTime getHoraDespertar() {
        return horaDespertar;
    }

    public void setHoraDespertar(LocalTime horaDespertar) {
        this.horaDespertar = horaDespertar;
    }

    public boolean isDespertarDiaSiguiente() {
        return despertarDiaSiguiente;
    }

    public void setDespertarDiaSiguiente(boolean despertarDiaSiguiente) {
        this.despertarDiaSiguiente = despertarDiaSiguiente;
    }

    public double getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(double duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    public MetaSueno getMetaSueno() {
        return metaSueno;
    }

    public void setMetaSueno(MetaSueno metaSueno) {
        this.metaSueno = metaSueno;
    }


    public void editarRutina(String nombre, LocalTime acostarse, LocalTime despertar) {
        this.nombre = nombre;
        this.horaAcostarse = acostarse;
        this.horaDespertar = despertar;
    }

    public void editarRutina(RutinaSueno datos) {
        editarRutina(datos.getNombre(), datos.getHoraAcostarse(), datos.getHoraDespertar());
    }

    protected String atributos() {
        return "idRutina=" + idRutina + ", " + "nombre='" + nombre + "'" + ", " + "diasInicio=" + Arrays.toString(diasInicio) + ", " + "horaAcostarse=" + horaAcostarse + ", " + "horaDespertar=" + horaDespertar + ", " + "despertarDiaSiguiente=" + despertarDiaSiguiente + ", " + "duracionHoras=" + duracionHoras + ", " + "metaSueno=" + (metaSueno == null ? null : metaSueno.getIdMeta());
    }

    @Override
    public String toString() {
        return "RutinaSueno{" + atributos() + "}";
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof RutinaSueno) || getClass() != objeto.getClass()) {
            return false;
        }
        RutinaSueno otro = (RutinaSueno) objeto;
        return idRutina != null && idRutina.equals(otro.idRutina);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), idRutina);
    }

}
