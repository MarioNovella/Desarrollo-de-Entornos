package proyectoED;

import java.util.*;

public class ProjectManager extends Empleado {
    private double plusGestion;
    private List<ProyectoSoftware> listaProyectosLiderados = new ArrayList<>();

    public ProjectManager(String id, String nombre, double tarifa, boolean disp, double plus) {
        super(id, nombre, tarifa, disp);
        this.plusGestion = plus;
    }

    public List<ProyectoSoftware> getListaProyectosLiderados() {
        return listaProyectosLiderados;
    }

    public void agregarProyectoLiderado(ProyectoSoftware p) {
        if (!listaProyectosLiderados.contains(p))
            listaProyectosLiderados.add(p);
    }

    public boolean aprobarPresupuesto(double coste, double max) {
        return coste <= max;
    }

    public void evaluarRiesgoProyecto(ProyectoSoftware p) {
        System.out.println("Riesgo " + p.getNombreProyecto() + ": "
                + (p.calcularCosteTotal() > p.getPresupuestoMaximo() ? "ALTO" : "BAJO"));
    }

    @Override
    public double calcularCosteJornada(int horas) {
        return horas * tarifaHora + plusGestion;
    }

    @Override
    public boolean puedeAsignarseAProyecto(int actuales) {
        return disponible;
    }

    @Override
    public void mostrarFicha() {
        System.out.println("[PM] " + nombre + " | Liderando: " + listaProyectosLiderados.size());
    }
}