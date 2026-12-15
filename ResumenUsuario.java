package mx.com.cuh.dto;

/** Resultado sencillo que la fachada entrega al cliente. */
public class ResumenUsuario {
    private final int id;
    private final String nombre;
    private final String correo;
    private final int totalActividades;
    private final String estado;
    private final String observacion;

    public ResumenUsuario(int id, String nombre, String correo,
            int totalActividades, String estado, String observacion) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.totalActividades = totalActividades;
        this.estado = estado;
        this.observacion = observacion;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public int getTotalActividades() { return totalActividades; }
    public String getEstado() { return estado; }
    public String getObservacion() { return observacion; }

    @Override
    public String toString() {
        return "Resumen del usuario\n"
                + "ID: " + id + "\n"
                + "Nombre: " + nombre + "\n"
                + "Correo: " + correo + "\n"
                + "Actividades registradas: " + totalActividades + "\n"
                + "Estado de consulta: " + estado + "\n"
                + "Observación: " + observacion;
    }
}
