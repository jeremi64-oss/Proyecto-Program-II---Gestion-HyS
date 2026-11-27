package ec.edu.uce.sghs.dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Objects;

public class CronogramaSemanal {

    private Long idCronograma;
    private String nombre;
    private String descripcion;
    private LocalDate fechaInicioSemana;
    private double cumplimientoSemanal;
    private MetaSueno metaSueno;
    private PlanItem[] planItems = new PlanItem[50];
    private int totalPlanItems;

    // Constructor sin argumentos: valores por defecto
    public CronogramaSemanal() {
        this(0L, "", "", LocalDate.now(), 0.0, null);
    }

    // Constructor con argumentos
    public CronogramaSemanal(Long idCronograma, String nombre, String descripcion, LocalDate fechaInicioSemana, double cumplimientoSemanal, MetaSueno metaSueno) {
        this.idCronograma = idCronograma;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaInicioSemana = fechaInicioSemana;
        this.cumplimientoSemanal = cumplimientoSemanal;
        this.metaSueno = metaSueno;
    }

    public Long getIdCronograma() {
        return idCronograma;
    }

    public void setIdCronograma(Long idCronograma) {
        this.idCronograma = idCronograma;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFechaInicioSemana() {
        return fechaInicioSemana;
    }

    public void setFechaInicioSemana(LocalDate fechaInicioSemana) {
        this.fechaInicioSemana = fechaInicioSemana;
    }

    public double getCumplimientoSemanal() {
        return cumplimientoSemanal;
    }

    public void setCumplimientoSemanal(double cumplimientoSemanal) {
        this.cumplimientoSemanal = cumplimientoSemanal;
    }

    public MetaSueno getMetaSueno() {
        return metaSueno;
    }

    public void setMetaSueno(MetaSueno metaSueno) {
        this.metaSueno = metaSueno;
    }


    // ---- Relacion uno a muchos con arreglo: planItems ----
    public PlanItem[] getPlanItems() {
        return Arrays.copyOf(planItems, totalPlanItems);
    }

    public int getTotalPlanItems() {
        return totalPlanItems;
    }

    public boolean agregarPlanItem(PlanItem x) {
        if (x == null || totalPlanItems == planItems.length) {
            return false;
        }
        for (int i = 0; i < totalPlanItems; i++) {
            if (esDuplicadoPlanItem(planItems[i], x)) {
                return false;
            }
        }
        planItems[totalPlanItems++] = x;
        return true;
    }

    public PlanItem consultarPlanItem(Long id) {
        int posicion = indicePlanItem(id);
        return posicion < 0 ? null : planItems[posicion];
    }

    public boolean editarPlanItem(PlanItem datos) {
        if (datos == null) {
            return false;
        }
        int posicion = indicePlanItem(datos.getIdPlanItem());
        if (posicion < 0) {
            return false;
        }
        if (existeDuplicadoPlanItem(datos, datos.getIdPlanItem())) {
            return false;
        }
        planItems[posicion] = datos;
        return true;
    }

    public boolean existeDuplicadoPlanItem(PlanItem candidato, Long idExcluir) {
        for (int i = 0; i < totalPlanItems; i++) {
            if (!planItems[i].getIdPlanItem().equals(idExcluir) && esDuplicadoPlanItem(planItems[i], candidato)) {
                return true;
            }
        }
        return false;
    }

    public boolean eliminarPlanItem(Long id) {
        int posicion = indicePlanItem(id);
        if (posicion < 0) {
            return false;
        }
        for (int i = posicion; i < totalPlanItems - 1; i++) {
            planItems[i] = planItems[i + 1];
        }
        planItems[--totalPlanItems] = null;
        return true;
    }

    public boolean eliminarPlanItem(PlanItem x) {
        return x != null && eliminarPlanItem(x.getIdPlanItem());
    }

    public long siguienteIdPlanItem() {
        long maximo = 0;
        for (int i = 0; i < totalPlanItems; i++) {
            Long actual = planItems[i].getIdPlanItem();
            if (actual != null && actual > maximo) {
                maximo = actual;
            }
        }
        return maximo + 1;
    }

    private int indicePlanItem(Long id) {
        for (int i = 0; i < totalPlanItems; i++) {
            if (planItems[i].getIdPlanItem().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    private boolean esDuplicadoPlanItem(PlanItem a, PlanItem b) {
        return a.equals(b) || (Objects.equals(a.getDiaSemana(), b.getDiaSemana()) && a.getHoraInicio().isBefore(b.getHoraFin()) && b.getHoraInicio().isBefore(a.getHoraFin()));
    }


    protected String atributos() {
        return "idCronograma=" + idCronograma + ", " + "nombre='" + nombre + "'" + ", " + "descripcion='" + descripcion + "'" + ", " + "fechaInicioSemana=" + fechaInicioSemana + ", " + "cumplimientoSemanal=" + cumplimientoSemanal + ", " + "metaSueno=" + (metaSueno == null ? null : metaSueno.getIdMeta()) + ", " + "totalPlanItems=" + totalPlanItems;
    }

    @Override
    public String toString() {
        return "CronogramaSemanal{" + atributos() + "}";
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof CronogramaSemanal) || getClass() != objeto.getClass()) {
            return false;
        }
        CronogramaSemanal otro = (CronogramaSemanal) objeto;
        return idCronograma != null && idCronograma.equals(otro.idCronograma);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), idCronograma);
    }

}
