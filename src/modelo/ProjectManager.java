package modelo;

import java.util.ArrayList;
import java.util.List;

public class ProjectManager extends Empleado {
    private double plusGestion;
    private List<ProyectoSoftware> listaProyectosLiderados;

    public ProjectManager(String idEmpleado, String nombre, double tarifaHora, boolean disponible,
                          double plusGestion) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.plusGestion = plusGestion;

        //no hace falta definir tipo <> porque el new coge la clase del listado del que sale
        this.listaProyectosLiderados = new ArrayList<>();
    }

    @Override
    public double calcularCosteJornada(int horas) {
        if (horas <= 0) {
            return 0.0;
        }
        return (horas * tarifaHora) + plusGestion;
    }

    @Override
    public void mostrarFicha() {
        System.out.println("=== Ficha Project Manager ===");
        System.out.println("ID: " + idEmpleado + " | Nombre: " + nombre);
        System.out.println("Tarifa/hora: " + tarifaHora + " EUR | Plus gestion: " + plusGestion + " EUR");
        System.out.println("Proyectos liderados (" + listaProyectosLiderados.size() + "): " + nombresProyectos());
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return true;
    }

    public void aprobarPresupuesto() {
        System.out.println("El Project Manager " + nombre + " ha aprobado el presupuesto.");
    }

    public void evaluarRiesgoProyecto() {
        System.out.println("El Project Manager " + nombre + " ha evaluado los riesgos del proyecto.");
    }

    private String nombresProyectos() {
        if (listaProyectosLiderados.isEmpty()) {
            return "Ninguno";
        }
        List<String> nombres = new ArrayList<>();
        for (ProyectoSoftware p : listaProyectosLiderados) {
            nombres.add(p.getNombre());
        }
        return String.join(", ", nombres);
    }

    public double getPlusGestion() {
        return plusGestion;
    }

    public void setPlusGestion(double plusGestion) {
        this.plusGestion = plusGestion;
    }

    public List<ProyectoSoftware> getListaProyectosLiderados() {
        return listaProyectosLiderados;
    }

    public void setListaProyectosLiderados(List<ProyectoSoftware> listaProyectosLiderados) {
        this.listaProyectosLiderados = listaProyectosLiderados;
    }
}