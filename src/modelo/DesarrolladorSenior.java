package modelo;

import java.util.ArrayList;
import java.util.List;

public class DesarrolladorSenior extends Empleado {
    private double plusEspecialidad;

    //listadoProyectos solo almacena datos tipo ProyectoSoftware
    private List<ProyectoSoftware> listaProyectos;

    public DesarrolladorSenior(String idEmpleado, String nombre, double tarifaHora, boolean disponible,
                               double plusEspecialidad) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.plusEspecialidad = plusEspecialidad;
        this.listaProyectos = new ArrayList<>();
    }

    @Override

    // no hace falta else pq return lo termina/cierra, hay que tener cuidado porque si hay algo despues del return el programa da error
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
        // si no tiene ningun dato la lista, devuelve ninguno y el resto del programa ya no se ejecuta
        if (listaProyectos.isEmpty()) {
            return "Ninguno";
        }
        List<String> nombres = new ArrayList<>();

        //segun los elementos de listaaparoyectos los va asignando a p y p lo va cambiando en cada iteración(cada elemento de listaProyectos)
        for (ProyectoSoftware p : listaProyectos) {

            //utiliza el nombre del proyecto y lo añade a la lista nombres (List<String> nombres)
            nombres.add(p.getNombre());
        }
        // String.join es una función especial clase string que toma como parametros un separador string y un listado string: a, b, c, ...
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