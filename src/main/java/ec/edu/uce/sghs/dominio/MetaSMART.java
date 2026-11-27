package ec.edu.uce.sghs.dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Objects;

public class MetaSMART {

    protected Long idMeta;
    protected String descripcionEspecifica;
    protected double valorMedible;
    protected String unidadMedida;
    protected LocalDate fechaInicio;
    protected LocalDate fechaFin;

    // Constructor sin argumentos: valores por defecto
    public MetaSMART() {
        this(0L, "", 0.0, "", LocalDate.now(), LocalDate.now());
    }

    // Constructor con argumentos
    public MetaSMART(Long idMeta, String descripcionEspecifica, double valorMedible, String unidadMedida, LocalDate fechaInicio, LocalDate fechaFin) {
        this.idMeta = idMeta;
        this.descripcionEspecifica = descripcionEspecifica;
        this.valorMedible = valorMedible;
        this.unidadMedida = unidadMedida;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public Long getIdMeta() {
        return idMeta;
    }

    public void setIdMeta(Long idMeta) {
        this.idMeta = idMeta;
    }

    public String getDescripcionEspecifica() {
        return descripcionEspecifica;
    }

    public void setDescripcionEspecifica(String descripcionEspecifica) {
        this.descripcionEspecifica = descripcionEspecifica;
    }

    public double getValorMedible() {
        return valorMedible;
    }

    public void setValorMedible(double valorMedible) {
        this.valorMedible = valorMedible;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }


    protected String atributos() {
        return "idMeta=" + idMeta + ", " + "descripcionEspecifica='" + descripcionEspecifica + "'" + ", " + "valorMedible=" + valorMedible + ", " + "unidadMedida='" + unidadMedida + "'" + ", " + "fechaInicio=" + fechaInicio + ", " + "fechaFin=" + fechaFin;
    }

    @Override
    public String toString() {
        return "MetaSMART{" + atributos() + "}";
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof MetaSMART) || getClass() != objeto.getClass()) {
            return false;
        }
        MetaSMART otro = (MetaSMART) objeto;
        return idMeta != null && idMeta.equals(otro.idMeta);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), idMeta);
    }

}
