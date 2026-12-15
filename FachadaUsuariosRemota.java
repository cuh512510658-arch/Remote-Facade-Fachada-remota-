package mx.com.cuh.interfaces;

import mx.com.cuh.dto.ResumenUsuario;

/** Interfaz de grano grueso que representa el punto de entrada remoto. */
public interface FachadaUsuariosRemota {
    ResumenUsuario consultarResumenUsuario(int idUsuario);
}
