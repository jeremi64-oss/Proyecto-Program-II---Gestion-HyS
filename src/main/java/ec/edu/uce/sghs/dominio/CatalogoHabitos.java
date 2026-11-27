package ec.edu.uce.sghs.dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Objects;

public class CatalogoHabitos {

    private Long idCatalogo;
    private String categoria;
    private String version;
    private Habito[] plantillas = new Habito[50];
    private int totalPlantillas;

    // Constructor sin argumentos: valores por defecto
    public CatalogoHabitos() {
        this(0L, "", "1.0");
    }

    // Constructor con argumentos
    public CatalogoHabitos(Long idCatalogo, String categoria, String version) {
        this.idCatalogo = idCatalogo;
        this.categoria = categoria;
        this.version = version;
    }

    public Long getIdCatalogo() {
        return idCatalogo;
    }

    public void setIdCatalogo(Long idCatalogo) {
        this.idCatalogo = idCatalogo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }


    // ---- Relacion uno a muchos con arreglo: plantillas ----
    public Habito[] getPlantillas() {
        return Arrays.copyOf(plantillas, totalPlantillas);
    }

    public int getTotalPlantillas() {
        return totalPlantillas;
    }

    public boolean agregarPlantilla(Habito x) {
        if (x == null || totalPlantillas == plantillas.length) {
            return false;
        }
        for (int i = 0; i < totalPlantillas; i++) {
            if (esDuplicadoPlantilla(plantillas[i], x)) {
                return false;
            }
        }
        plantillas[totalPlantillas++] = x;
        return true;
    }

    public Habito consultarPlantilla(Long id) {
        int posicion = indicePlantilla(id);
        return posicion < 0 ? null : plantillas[posicion];
    }

    public boolean editarPlantilla(Habito datos) {
        if (datos == null) {
            return false;
        }
        int posicion = indicePlantilla(datos.getIdHabito());
        if (posicion < 0) {
            return false;
        }
        if (existeDuplicadoPlantilla(datos, datos.getIdHabito())) {
            return false;
        }
        plantillas[posicion] = datos;
        return true;
    }

    public boolean existeDuplicadoPlantilla(Habito candidato, Long idExcluir) {
        for (int i = 0; i < totalPlantillas; i++) {
            if (!plantillas[i].getIdHabito().equals(idExcluir) && esDuplicadoPlantilla(plantillas[i], candidato)) {
                return true;
            }
        }
        return false;
    }

    public boolean eliminarPlantilla(Long id) {
        int posicion = indicePlantilla(id);
        if (posicion < 0) {
            return false;
        }
        for (int i = posicion; i < totalPlantillas - 1; i++) {
            plantillas[i] = plantillas[i + 1];
        }
        plantillas[--totalPlantillas] = null;
        return true;
    }

    public boolean eliminarPlantilla(Habito x) {
        return x != null && eliminarPlantilla(x.getIdHabito());
    }

    public long siguienteIdPlantilla() {
        long maximo = 0;
        for (int i = 0; i < totalPlantillas; i++) {
            Long actual = plantillas[i].getIdHabito();
            if (actual != null && actual > maximo) {
                maximo = actual;
            }
        }
        return maximo + 1;
    }

    private int indicePlantilla(Long id) {
        for (int i = 0; i < totalPlantillas; i++) {
            if (plantillas[i].getIdHabito().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    private boolean esDuplicadoPlantilla(Habito a, Habito b) {
        return a.equals(b) || (a.getNombre() != null && a.getNombre().equalsIgnoreCase(b.getNombre()));
    }


    public Habito[] listarPorTipo(String tipo) {
        int cantidad = 0;
        Habito[] encontrados = new Habito[totalPlantillas];
        for (int i = 0; i < totalPlantillas; i++) {
            if (plantillas[i].getClass().getSimpleName().equalsIgnoreCase("Habito" + tipo)) {
                encontrados[cantidad++] = plantillas[i];
            }
        }
        return Arrays.copyOf(encontrados, cantidad);
    }

    public Habito[] listarPorPolaridad(String polaridad) {
        int cantidad = 0;
        Habito[] encontrados = new Habito[totalPlantillas];
        for (int i = 0; i < totalPlantillas; i++) {
            if (plantillas[i].getPolaridad() != null && plantillas[i].getPolaridad().equalsIgnoreCase(polaridad)) {
                encontrados[cantidad++] = plantillas[i];
            }
        }
        return Arrays.copyOf(encontrados, cantidad);
    }

    protected String atributos() {
        return "idCatalogo=" + idCatalogo + ", " + "categoria='" + categoria + "'" + ", " + "version='" + version + "'" + ", " + "totalPlantillas=" + totalPlantillas;
    }

    @Override
    public String toString() {
        return "CatalogoHabitos{" + atributos() + "}";
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof CatalogoHabitos) || getClass() != objeto.getClass()) {
            return false;
        }
        CatalogoHabitos otro = (CatalogoHabitos) objeto;
        return idCatalogo != null && idCatalogo.equals(otro.idCatalogo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), idCatalogo);
    }

}
