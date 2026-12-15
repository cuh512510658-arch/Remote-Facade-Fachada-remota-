package mx.com.cuh.fachada;

import mx.com.cuh.dto.ResumenUsuario;
import mx.com.cuh.interfaces.FachadaUsuariosRemota;
import mx.com.cuh.servicios.ServicioActividades;
import mx.com.cuh.servicios.ServicioUsuarios;
import mx.com.cuh.servicios.ServicioUsuarios.DatosUsuario;

/**
 * Implementación local de Remote Facade.
 * Coordina servicios internos y traduce sus respuestas a un resultado de negocio.
 */
public class FachadaUsuariosRemotaLocal implements FachadaUsuariosRemota {
    private final ServicioUsuarios servicioUsuarios;
    private final ServicioActividades servicioActividades;

    public FachadaUsuariosRemotaLocal(ServicioUsuarios servicioUsuarios,
            ServicioActividades servicioActividades) {
        this.servicioUsuarios = servicioUsuarios;
        this.servicioActividades = servicioActividades;
    }

    @Override
    public ResumenUsuario consultarResumenUsuario(int idUsuario) {
        System.out.println("[FachadaRemota] Iniciando consulta de alto nivel...");
        DatosUsuario usuario = servicioUsuarios.obtenerUsuario(idUsuario);

        int actividades;
        String estado;
        String observacion;

        try {
            actividades = servicioActividades.contarActividades(idUsuario);
            estado = "COMPLETA";
            observacion = "Se consultaron correctamente los servicios internos.";
        } catch (IllegalStateException e) {
            // Política de ejemplo: devolver datos básicos y marcar el resultado como parcial.
            System.out.println("[FachadaRemota] Aviso: " + e.getMessage());
            actividades = -1;
            estado = "PARCIAL";
            observacion = "No fue posible consultar actividades. " +
                    "Los datos básicos sí están disponibles.";
        }

        return new ResumenUsuario(usuario.getId(), usuario.getNombre(),
                usuario.getCorreo(), actividades, estado, observacion);
    }
}
