package proyectoED;

public abstract class Empleado {
    protected String idEmpleado, nombre;
    protected double tarifaHora;
    protected boolean disponible;

    public Empleado(String id, String nombre, double tarifa, boolean disp) {
        this.idEmpleado = id;
        this.nombre = nombre;
        this.tarifaHora = tarifa;
        this.disponible = disp;
    }

    public String getNombre() {
        return nombre;
    }

    public double getTarifaHora() {
        return tarifaHora;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disp) {
        this.disponible = disp;
    }

    public double calcularCosteJornada(int horas) {
        return horas * tarifaHora;
    }

    public abstract void mostrarFicha();

    public abstract boolean puedeAsignarseAProyecto(int proyectosActuales);
}