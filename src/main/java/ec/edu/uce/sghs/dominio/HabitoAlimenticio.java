package ec.edu.uce.sghs.dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Objects;

public class HabitoAlimenticio extends Habito {

    private String tipoComida;
    private int porcionesObjetivo;
    private LocalTime horaComidaObjetivo;

    // Constructor sin argumentos: valores por defecto
    public HabitoAlimenticio() {
        this(0L, "", "", "INCORPORAR", new String[0], 0, true, "", 1, LocalTime.of(12, 0));
    }

    // Constructor con argumentos
    public HabitoAlimenticio(Long idHabito, String nombre, String descripcion, String polaridad, String[] diasSemana, int rachaActual, boolean activo, String tipoComida, int porcionesObjetivo, LocalTime horaComidaObjetivo) {
        super(idHabito, nombre, descripcion, polaridad, diasSemana, rachaActual, activo);
        this.tipoComida = tipoComida;
        this.porcionesObjetivo = porcionesObjetivo;
        this.horaComidaObjetivo = horaComidaObjetivo;
    }

    public String getTipoComida() {
        return tipoComida;
    }

    public void setTipoComida(String tipoComida) {
        this.tipoComida = tipoComida;
    }

    public int getPorcionesObjetivo() {
        return porcionesObjetivo;
    }

    public void setPorcionesObjetivo(int porcionesObjetivo) {
        this.porcionesObjetivo = porcionesObjetivo;
    }

    public LocalTime getHoraComidaObjetivo() {
        return horaComidaObjetivo;
    }

    public void setHoraComidaObjetivo(LocalTime horaComidaObjetivo) {
        this.horaComidaObjetivo = horaComidaObjetivo;
    }


    public void configurarComida(String tipo, int porciones, LocalTime hora) {
        this.tipoComida = tipo;
        this.porcionesObjetivo = porciones;
        this.horaComidaObjetivo = hora;
    }

    public void configurarComida(HabitoAlimenticio datos) {
        configurarComida(datos.getTipoComida(), datos.getPorcionesObjetivo(), datos.getHoraComidaObjetivo());
    }

    @Override
    public String toString() {
        return "HabitoAlimenticio{" + atributos() + ", " + "tipoComida='" + tipoComida + "'" + ", " + "porcionesObjetivo=" + porcionesObjetivo + ", " + "horaComidaObjetivo=" + horaComidaObjetivo + "}";
    }

}
