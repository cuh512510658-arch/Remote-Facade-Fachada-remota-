package mx.com.cuh;

import mx.com.cuh.dto.ResumenUsuario;
import mx.com.cuh.fachada.FachadaUsuariosRemotaLocal;
import mx.com.cuh.interfaces.FachadaUsuariosRemota;
import mx.com.cuh.servicios.ServicioActividades;
import mx.com.cuh.servicios.ServicioUsuarios;

/** Cliente: solo conoce la interfaz de la fachada, no los servicios internos. */
public class AplicacionRemoteFacade {
    public static void main(String[] args) {
        ServicioUsuarios servicioUsuarios = new ServicioUsuarios();
        ServicioActividades servicioActividades = new ServicioActividades();

        FachadaUsuariosRemota fachada =
                new FachadaUsuariosRemotaLocal(servicioUsuarios, servicioActividades);

        System.out.println("=== CLIENTE DEL SISTEMA DISTRIBUIDO DE USUARIOS ===");

        System.out.println("\n--- Primera consulta: se simula una demora y un fallo ---");
        ResumenUsuario primerResultado = fachada.consultarResumenUsuario(7);
        System.out.println("\nRESULTADO PARA EL CLIENTE");
        System.out.println(primerResultado);

        System.out.println("\n--- Segunda consulta: el servicio de prueba responde ---");
        ResumenUsuario segundoResultado = fachada.consultarResumenUsuario(7);
        System.out.println("\nRESULTADO PARA EL CLIENTE");
        System.out.println(segundoResultado);

        System.out.println("\n=== FIN DE LA DEMOSTRACIÓN ===");
    }
}
