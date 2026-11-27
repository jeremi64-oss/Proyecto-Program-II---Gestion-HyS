package ec.edu.uce.sghs.dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Objects;

public class PlanItem {

    private Long idPlanItem;
    private String diaSemana;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private String estado;
    private Habito habito;

    // Constructor sin argumentos: valores por defecto
    public PlanItem() {
        this(0L, "LUNES", LocalTime.of(8, 0), LocalTime.of(9, 0), "PENDIENTE", null);
    }

    // Constructor con argumentos
    public PlanItem(Long idPlanItem, String diaSemana, LocalTime horaInicio, LocalTime horaFin, String estado, Habito habito) {
        this.idPlanItem = idPlanItem;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.estado = estado;
        this.habito = habito;
    }

    public Long getIdPlanItem() {
        return idPlanItem;
    }

    public void setIdPlanItem(Long idPlanItem) {
        this.idPlanItem = idPlanItem;
    }

    public String getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(String diaSemana) {
        this.diaSemana = diaSemana;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Habito getHabito() {
        return habito;
    }

    public void setHabito(Habito habito) {
        this.habito = habito;
    }


    public void marcarCompletado() {
        this.estado = "COMPLETADO";
    }

    public void reprogramar(String dia, LocalTime inicio, LocalTime fin) {
        this.diaSemana = dia;
        this.horaInicio = inicio;
        this.horaFin = fin;
    }

    public void reprogramar(PlanItem datos) {
        reprogramar(datos.getDiaSemana(), datos.getHoraInicio(), datos.getHoraFin());
    }

    protected String atributos() {
        return "idPlanItem=" + idPlanItem + ", " + "diaSemana='" + diaSemana + "'" + ", " + "horaInicio=" + horaInicio + ", " + "horaFin=" + horaFin + ", " + "estado='" + estado + "'" + ", " + "habito=" + (habito == null ? null : habito.getIdHabito());
    }

    @Override
    public String toString() {
        return "PlanItem{" + atributos() + "}";
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof PlanItem) || getClass() != objeto.getClass()) {
            return false;
        }
        PlanItem otro = (PlanItem) objeto;
        return idPlanItem != null && idPlanItem.equals(otro.idPlanItem);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), idPlanItem);
    }

}
