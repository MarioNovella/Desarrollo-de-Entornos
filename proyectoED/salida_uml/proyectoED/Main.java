package proyectoED;

public class Main {
    public static void main(String[] args) {
        ProjectManager pm = new ProjectManager("EMP-01", "Ana", 50, true, 200);
        DesarrolladorSenior senior = new DesarrolladorSenior("EMP-02", "Luis", 40, true, 100);
        DesarrolladorJunior junior1 = new DesarrolladorJunior("EMP-03", "Pedro", 20, true, senior);
        DesarrolladorJunior junior2 = new DesarrolladorJunior("EMP-04", "Marta", 20, true, "Luis");

        ProyectoSoftware alfa = new ProyectoSoftware("Proyecto Alfa", "Cliente A", 10000, pm);
        ProyectoSoftware beta = new ProyectoSoftware("Proyecto Beta", "Cliente B", 15000, pm);

        alfa.agregarEmpleado(pm);
        beta.agregarEmpleado(pm);
        alfa.agregarEmpleado(senior);
        beta.agregarEmpleado(senior);
        alfa.agregarEmpleado(junior1);
        beta.agregarEmpleado(junior1);
        beta.agregarEmpleado(junior2);

        Tarea t1 = new Tarea("T-101", "API", 10);
        t1.asignarEmpleado(senior);
        t1.imputarHoras(10);
        t1.finalizarTarea();
        alfa.agregarTarea(t1);

        Tarea t2 = new Tarea("T-102", "UI", 8);
        t2.asignarEmpleado(junior2);
        t2.imputarHoras(6);
        beta.agregarTarea(t2);

        alfa.generarInforme();
        beta.generarInforme();
    }
}