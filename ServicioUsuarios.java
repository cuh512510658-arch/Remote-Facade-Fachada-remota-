package mx.com.cuh.servicios;

/** Simula un servicio interno que obtiene los datos básicos de un usuario. */
public class ServicioUsuarios {
    public DatosUsuario obtenerUsuario(int idUsuario) {
        System.out.println("[ServicioUsuarios] Consultando usuario " + idUsuario + "...");
        pausa(250);
        if (idUsuario != 7) {
            throw new IllegalArgumentException("No existe el usuario con ID " + idUsuario);
        }
        return new DatosUsuario(7, "María López", "maria.lopez@cuh.edu.mx");
    }

    private void pausa(long milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("La consulta de usuarios fue interrumpida.", e);
        }
    }

    public static class DatosUsuario {
        private final int id;
        private final String nombre;
        private final String correo;

        public DatosUsuario(int id, String nombre, String correo) {
            this.id = id;
            this.nombre = nombre;
            this.correo = correo;
        }
        public int getId() { return id; }
        public String getNombre() { return nombre; }
        public String getCorreo() { return correo; }
    }
}
