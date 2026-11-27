package ec.edu.uce.sghs.dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Objects;
import ec.edu.uce.sghs.util.Validador;

public class GestorSeguimiento {

    private CatalogoHabitos catalogo;
    private Usuario[] usuarios = new Usuario[50];
    private int totalUsuarios;

    // Constructor sin argumentos: valores por defecto
    public GestorSeguimiento() {
        this(new CatalogoHabitos());
    }

    // Constructor con argumentos
    public GestorSeguimiento(CatalogoHabitos catalogo) {
        this.catalogo = catalogo;
    }

    public CatalogoHabitos getCatalogo() {
        return catalogo;
    }

    public void setCatalogo(CatalogoHabitos catalogo) {
        this.catalogo = catalogo;
    }


    // ---- Relacion uno a muchos con arreglo: usuarios ----
    public Usuario[] getUsuarios() {
        return Arrays.copyOf(usuarios, totalUsuarios);
    }

    public int getTotalUsuarios() {
        return totalUsuarios;
    }

    public boolean agregarUsuario(Usuario x) {
        if (!(x != null && Validador.validarCorreo(x.getCorreo()) && Validador.validarNombre(x.getNombre())) || totalUsuarios == usuarios.length) {
            return false;
        }
        for (int i = 0; i < totalUsuarios; i++) {
            if (esDuplicadoUsuario(usuarios[i], x)) {
                return false;
            }
        }
        usuarios[totalUsuarios++] = x;
        return true;
    }

    public Usuario consultarUsuario(Long id) {
        int posicion = indiceUsuario(id);
        return posicion < 0 ? null : usuarios[posicion];
    }

    public boolean editarUsuario(Usuario datos) {
        if (!(datos != null && Validador.validarCorreo(datos.getCorreo()) && Validador.validarNombre(datos.getNombre()))) {
            return false;
        }
        int posicion = indiceUsuario(datos.getIdUsuario());
        if (posicion < 0) {
            return false;
        }
        if (existeDuplicadoUsuario(datos, datos.getIdUsuario())) {
            return false;
        }
        usuarios[posicion] = datos;
        return true;
    }

    public boolean existeDuplicadoUsuario(Usuario candidato, Long idExcluir) {
        for (int i = 0; i < totalUsuarios; i++) {
            if (!usuarios[i].getIdUsuario().equals(idExcluir) && esDuplicadoUsuario(usuarios[i], candidato)) {
                return true;
            }
        }
        return false;
    }

    public boolean eliminarUsuario(Long id) {
        int posicion = indiceUsuario(id);
        if (posicion < 0) {
            return false;
        }
        for (int i = posicion; i < totalUsuarios - 1; i++) {
            usuarios[i] = usuarios[i + 1];
        }
        usuarios[--totalUsuarios] = null;
        return true;
    }

    public boolean eliminarUsuario(Usuario x) {
        return x != null && eliminarUsuario(x.getIdUsuario());
    }

    public long siguienteIdUsuario() {
        long maximo = 0;
        for (int i = 0; i < totalUsuarios; i++) {
            Long actual = usuarios[i].getIdUsuario();
            if (actual != null && actual > maximo) {
                maximo = actual;
            }
        }
        return maximo + 1;
    }

    private int indiceUsuario(Long id) {
        for (int i = 0; i < totalUsuarios; i++) {
            if (usuarios[i].getIdUsuario().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    private boolean esDuplicadoUsuario(Usuario a, Usuario b) {
        return a.equals(b) || a.getIdUsuario().equals(b.getIdUsuario());
    }


    public boolean gestionarCuenta(Usuario admin, Usuario objetivo, boolean activo) {
        if (admin == null || objetivo == null || !admin.tieneRol("ADMINISTRADOR") || consultarUsuario(objetivo.getIdUsuario()) == null) {
            return false;
        }
        objetivo.setActivo(activo);
        return true;
    }

    public boolean asignarRol(Usuario admin, Usuario objetivo, Rol rol) {
        if (admin == null || objetivo == null || rol == null || !admin.tieneRol("ADMINISTRADOR")
                || consultarUsuario(objetivo.getIdUsuario()) == null || !Validador.validarRol(rol.getTipo())) {
            return false;
        }
        objetivo.setRol(rol);
        return true;
    }

    public boolean asignarRol(Usuario admin, Usuario objetivo, String tipo) {
        return asignarRol(admin, objetivo, new Rol(objetivo == null ? 0L : objetivo.getIdUsuario(), tipo, "Rol " + tipo));
    }

    public boolean registrarSueno(Usuario usuario, LocalDate fecha, LocalTime dormir, LocalTime despertar) {
        if (usuario == null || fecha == null || dormir == null || despertar == null || consultarUsuario(usuario.getIdUsuario()) == null) {
            return false;
        }
        return usuario.agregarRegistroSueno(new RegistroSueno(usuario.siguienteIdRegistroSueno(), fecha, dormir, despertar,
                RegistroSueno.calcularHoras(dormir, despertar)));
    }

    protected String atributos() {
        return "catalogo=" + (catalogo == null ? null : catalogo.getIdCatalogo()) + ", " + "totalUsuarios=" + totalUsuarios;
    }

    @Override
    public String toString() {
        return "GestorSeguimiento{" + atributos() + "}";
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof GestorSeguimiento) || getClass() != objeto.getClass()) {
            return false;
        }
        GestorSeguimiento otro = (GestorSeguimiento) objeto;
        return catalogo != null && catalogo.equals(otro.catalogo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), catalogo);
    }

}
