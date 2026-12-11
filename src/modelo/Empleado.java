package modelo;

public abstract class Empleado {
    protected String idEmpleado;
    protected String nombre;
    protected double tarifaHora;
    protected boolean disponible;

    public Empleado(String idEmpleado, String nombre, double tarifaHora, boolean disponible) {
        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.tarifaHora = tarifaHora;
        this.disponible = disponible;
    }

    public double calcularCosteJornada(int horas) {
        if (horas <= 0) {
            return 0.0;
        }
        return horas * tarifaHora;
    }

    //define esta función para padre y obliga a los hijos implemntar esta función (obligatoriamente sino da error)
    public abstract void mostrarFicha();

    public abstract boolean puedeAsignarseAProyecto(int proyectosActuales);

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getTarifaHora() {
        return tarifaHora;
    }

    public void setTarifaHora(double tarifaHora) {
        this.tarifaHora = tarifaHora;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    // cuando el empleado lo commbierta a string me devolvera los datos string que yo asigne
    @Override
    public String toString() {
        //getSimpleName() me da el nombre de la clase si es clase hijo me devuleve ese dato no el del padre
        return nombre + " (" + idEmpleado + ") - " + getClass().getSimpleName();
    }
}