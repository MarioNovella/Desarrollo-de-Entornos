package proyectoED;

import java.util.*;

public class ProyectoSoftware {
    private String nombreProyecto, cliente;
    private double presupuestoMaximo;
    private ProjectManager managerResponsable;
    private List<Empleado> equipoTrabajo = new ArrayList<>();
    private List<Tarea> listaTareas = new ArrayList<>();

    public ProyectoSoftware(String nombre, String cliente, double presupuesto, ProjectManager pm) {
        this.nombreProyecto = nombre;
        this.cliente = cliente;
        this.presupuestoMaximo = presupuesto;
        this.managerResponsable = pm;
        if (pm != null)
            pm.agregarProyectoLiderado(this);
    }

    public String getNombreProyecto() {
        return nombreProyecto;
    }

    public double getPresupuestoMaximo() {
        return presupuestoMaximo;
    }

    public void agregarTarea(Tarea t) {
        listaTareas.add(t);
    }

    public void agregarEmpleado(Empleado emp) {
        if (emp == null || equipoTrabajo.contains(emp))
            return;
        if (emp instanceof DesarrolladorJunior jr) {
            if (!jr.puedeAsignarseAProyecto(jr.getProyectoAsignado() != null ? 1 : 0)) {
                System.out.println("ADVERTENCIA: " + jr.getNombre() + " ya está asignado a otro proyecto. Bloqueado en "
                        + nombreProyecto);
                return;
            }
            jr.setProyectoAsignado(this);
        } else if (emp instanceof DesarrolladorSenior sr) {
            if (!sr.puedeAsignarseAProyecto(sr.getListaProyectos().size()))
                return;
            sr.agregarProyecto(this);
        } else if (emp instanceof ProjectManager pm) {
            if (!pm.puedeAsignarseAProyecto(pm.getListaProyectosLiderados().size()))
                return;
            pm.agregarProyectoLiderado(this);
        }
        equipoTrabajo.add(emp);
    }

    public double calcularCosteTotal() {
        double total = 0;
        for (Tarea t : listaTareas)
            total += t.calcularCosteTarea();
        return total;
    }

    public double calcularProgreso() {
        if (listaTareas.isEmpty())
            return 0;
        long fin = listaTareas.stream().filter(t -> t.getEstado() == EstadoTarea.FINALIZADA).count();
        return (fin * 100.0) / listaTareas.size();
    }

    public void generarInforme() {
        System.out.println("=== " + nombreProyecto + " (" + cliente + ") ===");
        System.out.println("Coste: " + calcularCosteTotal() + "€ / " + presupuestoMaximo + "€ | Progreso: "
                + calcularProgreso() + "%");
        for (Empleado e : equipoTrabajo)
            e.mostrarFicha();
        if (managerResponsable != null)
            managerResponsable.evaluarRiesgoProyecto(this);
    }
}