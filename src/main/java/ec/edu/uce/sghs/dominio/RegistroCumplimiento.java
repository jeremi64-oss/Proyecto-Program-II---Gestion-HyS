package ec.edu.uce.sghs.dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Objects;

public class RegistroCumplimiento {

    private Long idRegistro;
    private LocalDate fecha;
    private boolean cumplido;

    // Constructor sin argumentos: valores por defecto
    public RegistroCumplimiento() {
        this(0L, LocalDate.now(), false);
    }

    // Constructor con argumentos
    public RegistroCumplimiento(Long idRegistro, LocalDate fecha, boolean cumplido) {
        this.idRegistro = idRegistro;
        this.fecha = fecha;
        this.cumplido = cumplido;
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

    public boolean isCumplido() {
        return cumplido;
    }

    public void setCumplido(boolean cumplido) {
        this.cumplido = cumplido;
    }


    protected String atributos() {
        return "idRegistro=" + idRegistro + ", " + "fecha=" + fecha + ", " + "cumplido=" + cumplido;
    }

    @Override
    public String toString() {
        return "RegistroCumplimiento{" + atributos() + "}";
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof RegistroCumplimiento) || getClass() != objeto.getClass()) {
            return false;
        }
        RegistroCumplimiento otro = (RegistroCumplimiento) objeto;
        return idRegistro != null && idRegistro.equals(otro.idRegistro);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), idRegistro);
    }

}
