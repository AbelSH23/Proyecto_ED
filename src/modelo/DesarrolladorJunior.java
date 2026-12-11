package modelo;

public class DesarrolladorJunior extends Empleado {
    private DesarrolladorSenior tutorAsignado;
    private ProyectoSoftware proyectoAsignado;

    public DesarrolladorJunior(String idEmpleado, String nombre, double tarifaHora, boolean disponible,
                               DesarrolladorSenior tutorAsignado, ProyectoSoftware proyectoAsignado) {

        //super ejecuta fución/constructor del padre (si tiene overrive ejecuta tambien la del padre)
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.tutorAsignado = tutorAsignado;
        this.proyectoAsignado = proyectoAsignado;

        //en esta parte si el desarrollador ya está en otro proyecto no puede estar disponible
        if (proyectoAsignado != null) {
            this.disponible = false;
        }
    }
    //override cambia la herencia de la funcion padre y en la de hijo puede implementar una diferente
    @Override
    public void mostrarFicha() {
        System.out.println("=== Ficha Desarrollador Junior ===");
        System.out.println("ID: " + idEmpleado + " | Nombre: " + nombre);
        System.out.println("Tarifa/hora: " + tarifaHora + " EUR | Disponible: " + disponible);

        //en vez de poner un if/else pongo un ternario que devuelve el nobre del proyecto o "ninguno"
        System.out.println("Tutor asignado: " + (tutorAsignado != null ? tutorAsignado.getNombre() : "Sin tutor"));
        System.out.println("Proyecto asignado: " + (proyectoAsignado != null ? proyectoAsignado.getNombre() : "Ninguno"));
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {

        // devuelve true si se cumple que esta libre y si no tiene proyectos asignados
        return proyectosActuales == 0 && proyectoAsignado == null;
    }
    //getter obtiene valores
    public DesarrolladorSenior getTutorAsignado() {
        return tutorAsignado;
    }
    //setter establece valores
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