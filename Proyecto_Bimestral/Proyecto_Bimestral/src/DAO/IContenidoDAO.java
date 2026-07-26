package DAO;

import Modelo.Contenido;
import java.util.List;

/**
 * Interfaz para el acceso a datos de Contenido (DIP).
 * Los controladores dependen de esta interfaz, no de la implementación concreta.
 */
public interface IContenidoDAO {
    void insertar(Contenido contenido);
    Contenido obtenerPorId(int id);
    List<Contenido> obtenerTodos();
    List<Contenido> buscarPorGenero(String genero);
    List<Contenido> buscarPorTipo(String tipo);
    boolean existeContenido(int id);
    void eliminar(int id);
}
