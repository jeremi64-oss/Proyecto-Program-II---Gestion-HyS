package ec.edu.uce.sghs.dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Objects;

public class Rol {

    private Long idRol;
    private String tipo;
    private String descripcion;

    // Constructor sin argumentos: valores por defecto
    public Rol() {
        this(0L, "ESTUDIANTE", "");
    }

    // Constructor con argumentos
    public Rol(Long idRol, String tipo, String descripcion) {
        this.idRol = idRol;
        this.tipo = tipo;
        this.descripcion = descripcion;
    }

    public Long getIdRol() {
        return idRol;
    }

    public void setIdRol(Long idRol) {
        this.idRol = idRol;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }


    public boolean esAdministrador() {
        return "ADMINISTRADOR".equalsIgnoreCase(tipo);
    }

    protected String atributos() {
        return "idRol=" + idRol + ", " + "tipo='" + tipo + "'" + ", " + "descripcion='" + descripcion + "'";
    }

    @Override
    public String toString() {
        return "Rol{" + atributos() + "}";
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof Rol) || getClass() != objeto.getClass()) {
            return false;
        }
        Rol otro = (Rol) objeto;
        return idRol != null && idRol.equals(otro.idRol);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), idRol);
    }

}
