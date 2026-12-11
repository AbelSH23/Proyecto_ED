import modelo.DesarrolladorJunior;
import modelo.DesarrolladorSenior;
import modelo.EstadoTarea;
import modelo.ProjectManager;
import modelo.ProyectoSoftware;
import modelo.Tarea;

//esto es la clase ejecutable de prueba

public class Main {
    public static void main(String[] args) {
        ProjectManager pm1 = new ProjectManager("PM-01", "Laura Gomez", 50.0, true, 120.0);
        DesarrolladorSenior senior1 = new DesarrolladorSenior("SR-01", "Carlos Ruiz", 40.0, true, 80.0);
        DesarrolladorJunior junior1 = new DesarrolladorJunior("JR-01", "Sofia Lopez", 22.0, true, senior1, null);

        ProyectoSoftware proyectoA = new ProyectoSoftware("PRJ-01", "Portal Clientes", pm1);
        ProyectoSoftware proyectoB = new ProyectoSoftware("PRJ-02", "API Facturacion", pm1);

        proyectoA.asignarEmpleado(senior1);
        proyectoB.asignarEmpleado(senior1);

        proyectoA.asignarEmpleado(junior1);
        proyectoB.asignarEmpleado(junior1);

    //enum estado tarea nombreenum.nombrevalor

        Tarea t1 = new Tarea("T-01", "Diseno base de datos", 10, EstadoTarea.FINALIZADA, senior1);
        Tarea t2 = new Tarea("T-02", "Pantalla de login", 8, EstadoTarea.EN_PROCESO, junior1);
        Tarea t3 = new Tarea("T-03", "Pruebas integracion", 6, EstadoTarea.PENDIENTE, senior1);

        proyectoA.agregarTarea(t1);
        proyectoA.agregarTarea(t2);
        proyectoA.agregarTarea(t3);

        pm1.evaluarRiesgoProyecto();
        pm1.aprobarPresupuesto();
        proyectoA.mostrarInforme();
        proyectoB.mostrarInforme();
    }
}