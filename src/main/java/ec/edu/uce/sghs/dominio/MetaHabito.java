package ec.edu.uce.sghs.dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Objects;

public class MetaHabito extends MetaSMART {

    private int frecuenciaSemanal;
    private int rachaMinimaObjetivo;

    // Constructor sin argumentos: valores por defecto
    public MetaHabito() {
        this(0L, "", 0.0, "", LocalDate.now(), LocalDate.now(), 1, 1);
    }

    // Constructor con argumentos
    public MetaHabito(Long idMeta, String descripcionEspecifica, double valorMedible, String unidadMedida, LocalDate fechaInicio, LocalDate fechaFin, int frecuenciaSemanal, int rachaMinimaObjetivo) {
        super(idMeta, descripcionEspecifica, valorMedible, unidadMedida, fechaInicio, fechaFin);
        this.frecuenciaSemanal = frecuenciaSemanal;
        this.rachaMinimaObjetivo = rachaMinimaObjetivo;
    }

    public int getFrecuenciaSemanal() {
        return frecuenciaSemanal;
    }

    public void setFrecuenciaSemanal(int frecuenciaSemanal) {
        this.frecuenciaSemanal = frecuenciaSemanal;
    }

    public int getRachaMinimaObjetivo() {
        return rachaMinimaObjetivo;
    }

    public void setRachaMinimaObjetivo(int rachaMinimaObjetivo) {
        this.rachaMinimaObjetivo = rachaMinimaObjetivo;
    }


    public void configurarMeta(int frecuenciaSemanal, int rachaMinimaObjetivo) {
        this.frecuenciaSemanal = frecuenciaSemanal;
        this.rachaMinimaObjetivo = rachaMinimaObjetivo;
    }

    public void configurarMeta(MetaHabito datos) {
        configurarMeta(datos.getFrecuenciaSemanal(), datos.getRachaMinimaObjetivo());
    }

    @Override
    public String toString() {
        return "MetaHabito{" + atributos() + ", " + "frecuenciaSemanal=" + frecuenciaSemanal + ", " + "rachaMinimaObjetivo=" + rachaMinimaObjetivo + "}";
    }

}
