package DAO;

import Modelo.Contenido;
import java.util.List;

/**
 * Interfaz para el acceso a datos de Favoritos (DIP).
 */
public interface IFavoritoDAO {
    void agregar(int usuarioId, int contenidoId);
    List<Contenido> obtenerFavoritos(int usuarioId);
    boolean existeFavorito(int usuarioId, int contenidoId);
    void eliminar(int usuarioId, int contenidoId);
}
