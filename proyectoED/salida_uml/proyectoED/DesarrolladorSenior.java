package proyectoED;

import java.util.*;

public class DesarrolladorSenior extends Empleado {
    private double plusEspecialidad;
    private List<ProyectoSoftware> listaProyectos = new ArrayList<>();

    public DesarrolladorSenior(String id, String nombre, double tarifa, boolean disp, double plus) {
        super(id, nombre, tarifa, disp);
        this.plusEspecialidad = plus;
    }

    public List<ProyectoSoftware> getListaProyectos() {
        return listaProyectos;
    }

    public void agregarProyecto(ProyectoSoftware p) {
        if (!listaProyectos.contains(p))
            listaProyectos.add(p);
    }

    @Override
    public double calcularCosteJornada(int horas) {
        return horas * tarifaHora + plusEspecialidad;
    }

    @Override
    public boolean puedeAsignarseAProyecto(int actuales) {
        return disponible;
    }

    @Override
    public void mostrarFicha() {
        System.out.println("[Senior] " + nombre + " | Proyectos: " + listaProyectos.size());
    }
}