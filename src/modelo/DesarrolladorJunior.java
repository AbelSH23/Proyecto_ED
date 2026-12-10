package modelo;

public class DesarrolladorJunior extends Empleado {
    private DesarrolladorSenior tutorAsignado;
    private ProyectoSoftware proyectoAsignado;

    public DesarrolladorJunior(String idEmpleado, String nombre, double tarifaHora, boolean disponible,
                               DesarrolladorSenior tutorAsignado, ProyectoSoftware proyectoAsignado) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.tutorAsignado = tutorAsignado;
        this.proyectoAsignado = proyectoAsignado;
        if (proyectoAsignado != null) {
            this.disponible = false;
        }
    }

    @Override
    public void mostrarFicha() {
        System.out.println("=== Ficha Desarrollador Junior ===");
        System.out.println("ID: " + idEmpleado + " | Nombre: " + nombre);
        System.out.println("Tarifa/hora: " + tarifaHora + " EUR | Disponible: " + disponible);
        System.out.println("Tutor asignado: " + (tutorAsignado != null ? tutorAsignado.getNombre() : "Sin tutor"));
        System.out.println("Proyecto asignado: " + (proyectoAsignado != null ? proyectoAsignado.getNombre() : "Ninguno"));
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return proyectosActuales == 0 && proyectoAsignado == null;
    }

    public DesarrolladorSenior getTutorAsignado() {
        return tutorAsignado;
    }

    public void setTutorAsignado(DesarrolladorSenior tutorAsignado) {
        this.tutorAsignado = tutorAsignado;
    }

    public ProyectoSoftware getProyectoAsignado() {
        return proyectoAsignado;
    }

    public void setProyectoAsignado(ProyectoSoftware proyectoAsignado) {
        this.proyectoAsignado = proyectoAsignado;
        this.disponible = (proyectoAsignado == null);
    }
}