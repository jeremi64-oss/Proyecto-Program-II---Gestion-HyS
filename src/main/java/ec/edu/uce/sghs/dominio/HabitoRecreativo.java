package ec.edu.uce.sghs.dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Objects;

public class HabitoRecreativo extends Habito {

    private String tipoActividad;
    private int duracionObjetivoMinutos;
    private boolean requiereCompania;

    // Constructor sin argumentos: valores por defecto
    public HabitoRecreativo() {
        this(0L, "", "", "INCORPORAR", new String[0], 0, true, "", 30, false);
    }

    // Constructor con argumentos
    public HabitoRecreativo(Long idHabito, String nombre, String descripcion, String polaridad, String[] diasSemana, int rachaActual, boolean activo, String tipoActividad, int duracionObjetivoMinutos, boolean requiereCompania) {
        super(idHabito, nombre, descripcion, polaridad, diasSemana, rachaActual, activo);
        this.tipoActividad = tipoActividad;
        this.duracionObjetivoMinutos = duracionObjetivoMinutos;
        this.requiereCompania = requiereCompania;
    }

    public String getTipoActividad() {
        return tipoActividad;
    }

    public void setTipoActividad(String tipoActividad) {
        this.tipoActividad = tipoActividad;
    }

    public int getDuracionObjetivoMinutos() {
        return duracionObjetivoMinutos;
    }

    public void setDuracionObjetivoMinutos(int duracionObjetivoMinutos) {
        this.duracionObjetivoMinutos = duracionObjetivoMinutos;
    }

    public boolean isRequiereCompania() {
        return requiereCompania;
    }

    public void setRequiereCompania(boolean requiereCompania) {
        this.requiereCompania = requiereCompania;
    }


    public void configurarActividad(String tipo, int minutos, boolean enCompania) {
        this.tipoActividad = tipo;
        this.duracionObjetivoMinutos = minutos;
        this.requiereCompania = enCompania;
    }

    public void configurarActividad(HabitoRecreativo datos) {
        configurarActividad(datos.getTipoActividad(), datos.getDuracionObjetivoMinutos(), datos.isRequiereCompania());
    }

    @Override
    public String toString() {
        return "HabitoRecreativo{" + atributos() + ", " + "tipoActividad='" + tipoActividad + "'" + ", " + "duracionObjetivoMinutos=" + duracionObjetivoMinutos + ", " + "requiereCompania=" + requiereCompania + "}";
    }

}
