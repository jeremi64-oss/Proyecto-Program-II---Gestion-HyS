package ec.edu.uce.sghs.dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Objects;

public class HabitoEstudio extends Habito {

    private String asignatura;
    private int minutosPorSesion;
    private int minutosDescanso;

    // Constructor sin argumentos: valores por defecto
    public HabitoEstudio() {
        this(0L, "", "", "INCORPORAR", new String[0], 0, true, "", 45, 10);
    }

    // Constructor con argumentos
    public HabitoEstudio(Long idHabito, String nombre, String descripcion, String polaridad, String[] diasSemana, int rachaActual, boolean activo, String asignatura, int minutosPorSesion, int minutosDescanso) {
        super(idHabito, nombre, descripcion, polaridad, diasSemana, rachaActual, activo);
        this.asignatura = asignatura;
        this.minutosPorSesion = minutosPorSesion;
        this.minutosDescanso = minutosDescanso;
    }

    public String getAsignatura() {
        return asignatura;
    }

    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }

    public int getMinutosPorSesion() {
        return minutosPorSesion;
    }

    public void setMinutosPorSesion(int minutosPorSesion) {
        this.minutosPorSesion = minutosPorSesion;
    }

    public int getMinutosDescanso() {
        return minutosDescanso;
    }

    public void setMinutosDescanso(int minutosDescanso) {
        this.minutosDescanso = minutosDescanso;
    }


    public void configurarSesion(String asignatura, int estudio, int descanso) {
        this.asignatura = asignatura;
        this.minutosPorSesion = estudio;
        this.minutosDescanso = descanso;
    }

    public void configurarSesion(HabitoEstudio datos) {
        configurarSesion(datos.getAsignatura(), datos.getMinutosPorSesion(), datos.getMinutosDescanso());
    }

    @Override
    public String toString() {
        return "HabitoEstudio{" + atributos() + ", " + "asignatura='" + asignatura + "'" + ", " + "minutosPorSesion=" + minutosPorSesion + ", " + "minutosDescanso=" + minutosDescanso + "}";
    }

}
