package modelo;

import java.util.ArrayList;
import java.util.List;

public class ProyectoSoftware {
    private String codigo;
    private String nombre;
    private ProjectManager projectManager;
    private List<Empleado> equipo;
    private List<Tarea> tareas;

    public ProyectoSoftware(String codigo, String nombre, ProjectManager projectManager) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.projectManager = projectManager;
        this.equipo = new ArrayList<>();
        this.tareas = new ArrayList<>();
        if (projectManager != null) {
            this.equipo.add(projectManager);

            //en esta parte si projectManjer no tiene asignado este proyecto en su listado, le añade este proyecto al proyectManajer
            if (!projectManager.getListaProyectosLiderados().contains(this)) {
                projectManager.getListaProyectosLiderados().add(this);
            }
        }
    }

    public boolean asignarEmpleado(Empleado empleado) {
        if (empleado == null) {
            System.out.println("AVISO: No se puede asignar un empleado nulo al proyecto " + nombre);
            return false;
        }
        if (equipo.contains(empleado)) {
            System.out.println("AVISO: " + empleado.getNombre() + " ya forma parte del proyecto " + nombre);
            return false;
        }
        //instanceof revisa si una clase que extiende una clase padre es una clase hija especifica
        //si delante pongo el nombre de una variable "junir" empleado pasa a ser de tipo "desarroplladorjunior" (cast)
        // este if/else if sirve para que en caso de que el junior, senior y manaller no tengan asignaodos este proyecto los asigne
        if (empleado instanceof DesarrolladorJunior junior) {

            if (!junior.puedeAsignarseAProyecto(0)) {
                System.out.println("BLOQUEADO: El desarrollador junior " + junior.getNombre()
                        + " ya esta asignado al proyecto activo '"
                        + junior.getProyectoAsignado().getNombre()
                        + "' y solo puede tener 1 proyecto activo a la vez.");
                return false;
            }
            junior.setProyectoAsignado(this);
        } else if (empleado instanceof DesarrolladorSenior senior) {
            if (!senior.getListaProyectos().contains(this)) {
                senior.getListaProyectos().add(this);
            }
        } else if (empleado instanceof ProjectManager pm) {
            if (!pm.getListaProyectosLiderados().contains(this)) {
                pm.getListaProyectosLiderados().add(this);
            }
        }
    //añado el empleado a mi lista
        equipo.add(empleado);
        System.out.println("OK: " + empleado.getNombre() + " asignado al proyecto " + nombre);
        return true;
    }

    public void agregarTarea(Tarea tarea) {
        if (tarea != null) {
            tareas.add(tarea);
        }
    }

    public double calcularCosteTotal() {
        double total = 0.0;
        for (Tarea t : tareas) {
            total += t.calcularCosteEstimado();
        }
        return total;
    }

    public double calcularPorcentajeAvance() {
        if (tareas.isEmpty()) {
            return 0.0;
        }
        int finalizadas = 0;
        for (Tarea t : tareas) {

            if (t.getEstado() == EstadoTarea.FINALIZADA) {
                finalizadas++;
            }
        }
        return (finalizadas * 100.0) / tareas.size();
    }

    public void mostrarInforme() {
        System.out.println("==========================================");
        System.out.println("PROYECTO: " + nombre + " (" + codigo + ")");
        System.out.println("PM: " + (projectManager != null ? projectManager.getNombre() : "Sin asignar"));
        System.out.println("Miembros en equipo: " + equipo.size());
        for (Empleado e : equipo) {
            System.out.println("  - " + e);
        }
        System.out.println("Tareas (" + tareas.size() + "):");
        for (Tarea t : tareas) {
            System.out.println("  - " + t);
        }
        //(investigado con la IA)printf imprime texto formateado en consola usando una cadena de formato y una lista variable de argumentos
        System.out.printf("Avance: %.1f%% | Coste estimado tareas: %.2f EUR%n",
                calcularPorcentajeAvance(), calcularCosteTotal());
        System.out.println("==========================================");
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ProjectManager getProjectManager() {
        return projectManager;
    }

    public void setProjectManager(ProjectManager projectManager) {
        this.projectManager = projectManager;
    }

    public List<Empleado> getEquipo() {
        return equipo;
    }

    public List<Tarea> getTareas() {
        return tareas;
    }
}