package modelo;

public class Tarea {
    private String idTarea;
    private String titulo;
    private int horasEstimadas;
    private EstadoTarea estado;
    private Empleado responsable;

    public Tarea(String idTarea, String titulo, int horasEstimadas, EstadoTarea estado, Empleado responsable) {
        this.idTarea = idTarea;
        this.titulo = titulo;
        this.horasEstimadas = horasEstimadas;
        this.estado = estado != null ? estado : EstadoTarea.PENDIENTE;
        this.responsable = responsable;
    }

    public void cambiarEstado(EstadoTarea nuevoEstado) {
        if (nuevoEstado != null) {
            this.estado = nuevoEstado;
        }
    }

    public void asignarResponsable(Empleado nuevoResponsable) {
        this.responsable = nuevoResponsable;
    }

    public double calcularCosteEstimado() {
        if (responsable == null) {
            return 0.0;
        }
        return responsable.calcularCosteJornada(horasEstimadas);
    }

    public String getIdTarea() {
        return idTarea;
    }

    public void setIdTarea(String idTarea) {
        this.idTarea = idTarea;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getHorasEstimadas() {
        return horasEstimadas;
    }

    public void setHorasEstimadas(int horasEstimadas) {
        this.horasEstimadas = horasEstimadas;
    }

    public EstadoTarea getEstado() {
        return estado;
    }

    public void setEstado(EstadoTarea estado) {
        this.estado = estado;
    }

    public Empleado getResponsable() {
        return responsable;
    }

    public void setResponsable(Empleado responsable) {
        this.responsable = responsable;
    }

    @Override

    // convierte la tarea en un string
    public String toString() {
        String resp = (responsable != null) ? responsable.getNombre() : "Sin asignar";
        return "[" + idTarea + "] " + titulo + " (" + horasEstimadas + "h) - " + estado + " | Resp: " + resp;
    }
}