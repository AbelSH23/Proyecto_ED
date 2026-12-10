package modelo;

import java.util.ArrayList;
import java.util.List;

public class DesarrolladorSenior extends Empleado {
    private double plusEspecialidad;
    private List<ProyectoSoftware> listaProyectos;

    public DesarrolladorSenior(String idEmpleado, String nombre, double tarifaHora, boolean disponible,
                               double plusEspecialidad) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.plusEspecialidad = plusEspecialidad;
        this.listaProyectos = new ArrayList<>();
    }

    @Override
    public double calcularCosteJornada(int horas) {
        if (horas <= 0) {
            return 0.0;
        }
        return (horas * tarifaHora) + plusEspecialidad;
    }

    @Override
    public void mostrarFicha() {
        System.out.println("=== Ficha Desarrollador Senior ===");
        System.out.println("ID: " + idEmpleado + " | Nombre: " + nombre);
        System.out.println("Tarifa/hora: " + tarifaHora + " EUR | Plus especialidad: " + plusEspecialidad + " EUR");
        System.out.println("Proyectos asignados (" + listaProyectos.size() + "): " + nombresProyectos());
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return true;
    }

    private String nombresProyectos() {
        if (listaProyectos.isEmpty()) {
            return "Ninguno";
        }
        List<String> nombres = new ArrayList<>();
        for (ProyectoSoftware p : listaProyectos) {
            nombres.add(p.getNombre());
        }
        return String.join(", ", nombres);
    }

    public double getPlusEspecialidad() {
        return plusEspecialidad;
    }

    public void setPlusEspecialidad(double plusEspecialidad) {
        this.plusEspecialidad = plusEspecialidad;
    }

    public List<ProyectoSoftware> getListaProyectos() {
        return listaProyectos;
    }

    public void setListaProyectos(List<ProyectoSoftware> listaProyectos) {
        this.listaProyectos = listaProyectos;
    }
}