package proyectoED;

public class DesarrolladorJunior extends Empleado {
    private Object tutorAsignado;
    private ProyectoSoftware proyectoAsignado;

    public DesarrolladorJunior(String id, String nombre, double tarifa, boolean disp, Object tutor) {
        super(id, nombre, tarifa, disp);
        this.tutorAsignado = tutor;
    }

    public ProyectoSoftware getProyectoAsignado() {
        return proyectoAsignado;
    }

    public void setProyectoAsignado(ProyectoSoftware p) {
        this.proyectoAsignado = p;
        this.disponible = (p == null);
    }

    @Override
    public boolean puedeAsignarseAProyecto(int actuales) {
        return disponible && proyectoAsignado == null && actuales == 0;
    }

    @Override
    public void mostrarFicha() {
        String p = (proyectoAsignado != null) ? proyectoAsignado.getNombreProyecto() : "Ninguno";
        System.out.println("[Junior] " + nombre + " | Proyecto: " + p);
    }
}