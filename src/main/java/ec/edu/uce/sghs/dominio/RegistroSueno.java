package ec.edu.uce.sghs.dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Objects;

public class RegistroSueno {

    private Long idRegistro;
    private LocalDate fecha;
    private LocalTime horaAcostarse;
    private LocalTime horaDespertar;
    private double horasDormidas;

    // Constructor sin argumentos: valores por defecto
    public RegistroSueno() {
        this(0L, LocalDate.now(), LocalTime.of(22, 0), LocalTime.of(6, 0), 8.0);
    }

    // Constructor con argumentos
    public RegistroSueno(Long idRegistro, LocalDate fecha, LocalTime horaAcostarse, LocalTime horaDespertar, double horasDormidas) {
        this.idRegistro = idRegistro;
        this.fecha = fecha;
        this.horaAcostarse = horaAcostarse;
        this.horaDespertar = horaDespertar;
        this.horasDormidas = horasDormidas;
    }

    public Long getIdRegistro() {
        return idRegistro;
    }

    public void setIdRegistro(Long idRegistro) {
        this.idRegistro = idRegistro;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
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

    public double getHorasDormidas() {
        return horasDormidas;
    }

    public void setHorasDormidas(double horasDormidas) {
        this.horasDormidas = horasDormidas;
    }


    public static double calcularHoras(LocalTime dormir, LocalTime despertar) {
        long minutos = java.time.Duration.between(dormir, despertar).toMinutes();
        if (minutos <= 0) {
            minutos += 24 * 60;
        }
        return minutos / 60.0;
    }

    protected String atributos() {
        return "idRegistro=" + idRegistro + ", " + "fecha=" + fecha + ", " + "horaAcostarse=" + horaAcostarse + ", " + "horaDespertar=" + horaDespertar + ", " + "horasDormidas=" + horasDormidas;
    }

    @Override
    public String toString() {
        return "RegistroSueno{" + atributos() + "}";
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof RegistroSueno) || getClass() != objeto.getClass()) {
            return false;
        }
        RegistroSueno otro = (RegistroSueno) objeto;
        return idRegistro != null && idRegistro.equals(otro.idRegistro);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), idRegistro);
    }

}
