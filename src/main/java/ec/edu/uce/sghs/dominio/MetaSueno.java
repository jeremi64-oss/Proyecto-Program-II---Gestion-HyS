package ec.edu.uce.sghs.dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Objects;

public class MetaSueno extends MetaSMART {

    private LocalTime horaDormirObjetivo;
    private LocalTime horaDespertarObjetivo;
    private double horasSuenoOptimas;

    // Constructor sin argumentos: valores por defecto
    public MetaSueno() {
        this(0L, "", 0.0, "", LocalDate.now(), LocalDate.now(), LocalTime.of(22, 0), LocalTime.of(6, 0), 8.0);
    }

    // Constructor con argumentos
    public MetaSueno(Long idMeta, String descripcionEspecifica, double valorMedible, String unidadMedida, LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaDormirObjetivo, LocalTime horaDespertarObjetivo, double horasSuenoOptimas) {
        super(idMeta, descripcionEspecifica, valorMedible, unidadMedida, fechaInicio, fechaFin);
        this.horaDormirObjetivo = horaDormirObjetivo;
        this.horaDespertarObjetivo = horaDespertarObjetivo;
        this.horasSuenoOptimas = horasSuenoOptimas;
    }

    public LocalTime getHoraDormirObjetivo() {
        return horaDormirObjetivo;
    }

    public void setHoraDormirObjetivo(LocalTime horaDormirObjetivo) {
        this.horaDormirObjetivo = horaDormirObjetivo;
    }

    public LocalTime getHoraDespertarObjetivo() {
        return horaDespertarObjetivo;
    }

    public void setHoraDespertarObjetivo(LocalTime horaDespertarObjetivo) {
        this.horaDespertarObjetivo = horaDespertarObjetivo;
    }

    public double getHorasSuenoOptimas() {
        return horasSuenoOptimas;
    }

    public void setHorasSuenoOptimas(double horasSuenoOptimas) {
        this.horasSuenoOptimas = horasSuenoOptimas;
    }


    public void configurarMeta(LocalTime horaDormir, LocalTime horaDespertar, double horasOptimas) {
        this.horaDormirObjetivo = horaDormir;
        this.horaDespertarObjetivo = horaDespertar;
        this.horasSuenoOptimas = horasOptimas;
    }

    public void configurarMeta(MetaSueno datos) {
        configurarMeta(datos.getHoraDormirObjetivo(), datos.getHoraDespertarObjetivo(), datos.getHorasSuenoOptimas());
    }

    @Override
    public String toString() {
        return "MetaSueno{" + atributos() + ", " + "horaDormirObjetivo=" + horaDormirObjetivo + ", " + "horaDespertarObjetivo=" + horaDespertarObjetivo + ", " + "horasSuenoOptimas=" + horasSuenoOptimas + "}";
    }

}
