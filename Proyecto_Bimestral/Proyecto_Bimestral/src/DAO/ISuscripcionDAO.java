package DAO;

import Entidad.Suscripcion;
import java.util.List;

/**
 * Interfaz para el acceso a datos de Suscripción (DIP).
 */
public interface ISuscripcionDAO {
    void insertar(Suscripcion suscripcion);
    List<Suscripcion> obtenerPorUsuario(int usuarioId);
    Suscripcion obtenerActivaPorUsuario(int usuarioId);
    boolean tieneActiva(int usuarioId);
    void desactivar(int suscripcionId);
}
