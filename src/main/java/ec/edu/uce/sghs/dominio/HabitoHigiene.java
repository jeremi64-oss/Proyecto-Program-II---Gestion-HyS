package ec.edu.uce.sghs.dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Objects;

public class HabitoHigiene extends Habito {

    private String zonaCuidado;
    private int vecesAlDiaObjetivo;
    private int duracionMinutos;

    // Constructor sin argumentos: valores por defecto
    public HabitoHigiene() {
        this(0L, "", "", "INCORPORAR", new String[0], 0, true, "", 1, 5);
    }

    // Constructor con argumentos
    public HabitoHigiene(Long idHabito, String nombre, String descripcion, String polaridad, String[] diasSemana, int rachaActual, boolean activo, String zonaCuidado, int vecesAlDiaObjetivo, int duracionMinutos) {
        super(idHabito, nombre, descripcion, polaridad, diasSemana, rachaActual, activo);
        this.zonaCuidado = zonaCuidado;
        this.vecesAlDiaObjetivo = vecesAlDiaObjetivo;
        this.duracionMinutos = duracionMinutos;
    }

    public String getZonaCuidado() {
        return zonaCuidado;
    }

    public void setZonaCuidado(String zonaCuidado) {
        this.zonaCuidado = zonaCuidado;
    }

    public int getVecesAlDiaObjetivo() {
        return vecesAlDiaObjetivo;
    }

    public void setVecesAlDiaObjetivo(int vecesAlDiaObjetivo) {
        this.vecesAlDiaObjetivo = vecesAlDiaObjetivo;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }


    public void actualizarRutina(String zona, int veces, int minutos) {
        this.zonaCuidado = zona;
        this.vecesAlDiaObjetivo = veces;
        this.duracionMinutos = minutos;
    }

    public void actualizarRutina(HabitoHigiene datos) {
        actualizarRutina(datos.getZonaCuidado(), datos.getVecesAlDiaObjetivo(), datos.getDuracionMinutos());
    }

    @Override
    public String toString() {
        return "HabitoHigiene{" + atributos() + ", " + "zonaCuidado='" + zonaCuidado + "'" + ", " + "vecesAlDiaObjetivo=" + vecesAlDiaObjetivo + ", " + "duracionMinutos=" + duracionMinutos + "}";
    }

}
