package proyectoED;

public class Tarea {
    private String codigo, descripcion;
    private int horasEstimadas, horasReales;
    private EstadoTarea estado = EstadoTarea.PENDIENTE;
    private Empleado empleadoAsignado;

    public Tarea(String codigo, String descripcion, int horasEstimadas) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.horasEstimadas = horasEstimadas;
    }

    public EstadoTarea getEstado() {
        return estado;
    }

    public void asignarEmpleado(Empleado emp) {
        this.empleadoAsignado = emp;
        this.estado = EstadoTarea.EN_PROGRESO;
    }

    public void imputarHoras(int h) {
        this.horasReales += h;
    }

    public void finalizarTarea() {
        this.estado = EstadoTarea.FINALIZADA;
    }

    public double calcularCosteTarea() {
        if (empleadoAsignado == null)
            return 0;
        return empleadoAsignado.calcularCosteJornada(horasReales > 0 ? horasReales : horasEstimadas);
    }
}