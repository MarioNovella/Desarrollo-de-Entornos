package proyectoED;

public class proyecto1ED {
    public static void main(String[] args) {
        ProjectManager pm = new ProjectManager("EMP-01", "Laura", 50, true, 15);
        DesarrolladorSenior senior = new DesarrolladorSenior("EMP-02", "Carlos", 40, true, 10);
        DesarrolladorJunior j1 = new DesarrolladorJunior("EMP-03", "Sofía", 20, true, "Carlos");
        DesarrolladorJunior j2 = new DesarrolladorJunior("EMP-04", "Diego", 20, true, "Carlos");

        ProyectoSoftware alfa = new ProyectoSoftware("Proyecto Alfa", "Cliente A", 20000, pm);
        ProyectoSoftware beta = new ProyectoSoftware("Proyecto Beta", "Cliente B", 15000, pm);

        alfa.agregarEmpleado(pm);
        alfa.agregarEmpleado(senior);
        beta.agregarEmpleado(pm);
        beta.agregarEmpleado(senior);

        alfa.agregarEmpleado(j1);
        beta.agregarEmpleado(j1);

        Tarea t1 = new Tarea("T-101", "Backend", 12);
        t1.asignarEmpleado(senior);
        t1.imputarHoras(8);
        t1.setEstado(EstadoTarea.FINALIZADA);
        alfa.agregarTarea(t1);

        Tarea t2 = new Tarea("T-102", "Frontend", 10);
        t2.asignarEmpleado(j1);
        t2.imputarHoras(6);
        alfa.agregarTarea(t2);

        Tarea t3 = new Tarea("T-201", "Deploy", 8);
        t3.asignarEmpleado(senior);
        t3.imputarHoras(5);
        beta.agregarTarea(t3);

        pm.aprobarPresupuesto();
        pm.evaluarRiesgoProyecto();
        alfa.generarInforme();
        beta.generarInforme();
    }
}

enum EstadoTarea {
    PENDIENTE,
    EN_PROCESO,
    FINALIZADA
}

abstract class Empleado {
    protected String idEmpleado, nombre;
    protected double tarifaHora;
    protected boolean disponible;

    public Empleado(String id, String nombre, double tarifa, boolean disp) {
        this.idEmpleado = id;
        this.nombre = nombre;
        this.tarifaHora = tarifa;
        this.disponible = disp;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String id) {
        this.idEmpleado = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String n) {
        this.nombre = n;
    }

    public double getTarifaHora() {
        return tarifaHora;
    }

    public void setTarifaHora(double t) {
        this.tarifaHora = t;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean d) {
        this.disponible = d;
    }

    public double calcularCosteJornada(int horas) {
        return horas * tarifaHora;
    }

    public abstract void mostrarFicha();

    public abstract boolean puedeAsignarseAProyecto(int proyectosActuales);
}

class DesarrolladorJunior extends Empleado {
    private String tutorAsignado;
    private ProyectoSoftware proyectoAsignado;

    public DesarrolladorJunior(String id, String nombre, double tarifa, boolean disp, String tutor) {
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
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return proyectoAsignado == null && proyectosActuales == 0;
    }

    @Override
    public void mostrarFicha() {
        String p = (proyectoAsignado != null) ? proyectoAsignado.getNombreProyecto() : "Ninguno";
        System.out.println("[Junior] " + nombre + " | Tutor: " + tutorAsignado + " | Proyecto: " + p);
    }
}

class DesarrolladorSenior extends Empleado {
    private double plusEspecialidad;
    private int numProyectos;

    public DesarrolladorSenior(String id, String nombre, double tarifa, boolean disp, double plus) {
        super(id, nombre, tarifa, disp);
        this.plusEspecialidad = plus;
    }

    public void sumarProyecto() {
        numProyectos++;
    }

    @Override
    public double calcularCosteJornada(int horas) {
        return horas * (tarifaHora + plusEspecialidad);
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return true;
    }

    @Override
    public void mostrarFicha() {
        System.out.println("[Senior] " + nombre + " | Proyectos: " + numProyectos);
    }
}

class ProjectManager extends Empleado {
    private double plusGestion;
    private int numProyectosLiderados;

    public ProjectManager(String id, String nombre, double tarifa, boolean disp, double plus) {
        super(id, nombre, tarifa, disp);
        this.plusGestion = plus;
    }

    public void sumarProyecto() {
        numProyectosLiderados++;
    }

    public void aprobarPresupuesto() {
        System.out.println("Presupuesto aprobado por " + nombre);
    }

    public void evaluarRiesgoProyecto() {
        System.out.println("Riesgo evaluado por " + nombre);
    }

    @Override
    public double calcularCosteJornada(int horas) {
        return horas * (tarifaHora + plusGestion);
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return true;
    }

    @Override
    public void mostrarFicha() {
        System.out.println("[PM] " + nombre + " | Liderados: " + numProyectosLiderados);
    }
}

class Tarea {
    private String codigo, descripcion;
    private int horasEstimadas, horasReales;
    private EstadoTarea estado = EstadoTarea.PENDIENTE;
    private Empleado empleadoAsignado;

    public Tarea(String codigo, String descripcion, int horasEstimadas) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.horasEstimadas = horasEstimadas;
    }

    public void imputarHoras(int h) {
        horasReales += h;
        if (estado == EstadoTarea.PENDIENTE)
            estado = EstadoTarea.EN_PROCESO;
    }

    public void asignarEmpleado(Empleado emp) {
        this.empleadoAsignado = emp;
    }

    public double calcularCosteTarea() {
        return (empleadoAsignado != null) ? empleadoAsignado.calcularCosteJornada(horasReales) : 0;
    }

    public EstadoTarea getEstado() {
        return estado;
    }

    public void setEstado(EstadoTarea e) {
        this.estado = e;
    }

    public String resumen() {
        return codigo + " (" + estado + ") " + horasReales + "h -> " + calcularCosteTarea() + " EUR";
    }
}

class ProyectoSoftware {
    private String nombreProyecto, cliente;
    private double presupuestoMaximo;
    private ProjectManager managerResponsable;
    private Empleado e1, e2, e3;
    private Tarea t1, t2;

    public ProyectoSoftware(String nombre, String cliente, double presupuesto, ProjectManager pm) {
        this.nombreProyecto = nombre;
        this.cliente = cliente;
        this.presupuestoMaximo = presupuesto;
        this.managerResponsable = pm;
    }

    public String getNombreProyecto() {
        return nombreProyecto;
    }

    public void agregarEmpleado(Empleado emp) {
        if (emp == e1 || emp == e2 || emp == e3)
            return;
        if (emp instanceof DesarrolladorJunior jr) {
            if (!jr.puedeAsignarseAProyecto(jr.getProyectoAsignado() != null ? 1 : 0)) {
                System.out.println("ERROR: " + jr.getNombre() + " ya está en otro proyecto.");
                return;
            }
            jr.setProyectoAsignado(this);
        } else if (emp instanceof DesarrolladorSenior sr) {
            sr.sumarProyecto();
        } else if (emp instanceof ProjectManager pm) {
            pm.sumarProyecto();
        }

        if (e1 == null)
            e1 = emp;
        else if (e2 == null)
            e2 = emp;
        else if (e3 == null)
            e3 = emp;
    }

    public void agregarTarea(Tarea t) {
        if (t1 == null)
            t1 = t;
        else if (t2 == null)
            t2 = t;
    }

    public double calcularCosteTotal() {
        return (t1 != null ? t1.calcularCosteTarea() : 0) + (t2 != null ? t2.calcularCosteTarea() : 0);
    }

    public double calcularProgreso() {
        int total = (t1 != null ? 1 : 0) + (t2 != null ? 1 : 0);
        int fin = (t1 != null && t1.getEstado() == EstadoTarea.FINALIZADA ? 1 : 0)
                + (t2 != null && t2.getEstado() == EstadoTarea.FINALIZADA ? 1 : 0);
        return total == 0 ? 0 : (fin * 100.0) / total;
    }

    public void generarInforme() {
        System.out.println("\n=== " + nombreProyecto + " (" + cliente + ") ===");
        System.out.println("PM: " + managerResponsable.getNombre()
                + " | Coste: " + calcularCosteTotal() + "/" + presupuestoMaximo
                + " | Progreso: " + calcularProgreso() + "%");
        if (e1 != null)
            e1.mostrarFicha();
        if (e2 != null)
            e2.mostrarFicha();
        if (e3 != null)
            e3.mostrarFicha();
        if (t1 != null)
            System.out.println("  - " + t1.resumen());
        if (t2 != null)
            System.out.println("  - " + t2.resumen());
    }
}