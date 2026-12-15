package mx.com.cuh.servicios;

/**
 * Servicio de prueba: simula latencia y falla de forma controlada
 * en su primera invocación para demostrar el manejo de errores.
 */
public class ServicioActividades {
    private int numeroConsultas;

    public int contarActividades(int idUsuario) {
        numeroConsultas++;
        System.out.println("[ServicioActividades] Consultando actividad del usuario "
                + idUsuario + " (intento " + numeroConsultas + ")...");
        pausa(450);

        if (numeroConsultas == 1) {
            throw new IllegalStateException("Tiempo de espera agotado al consultar actividades.");
        }
        return 12;
    }

    private void pausa(long milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("La consulta de actividades fue interrumpida.", e);
        }
    }
}
