package DAO;

import Entidad.Usuario;
import java.util.List;

/**
 * Interfaz para el acceso a datos de Usuario (DIP).
 */
public interface IUsuarioDAO {
    void insertar(Usuario usuario);
    Usuario obtenerPorId(int id);
    Usuario obtenerPorCorreo(String correo);
    List<Usuario> obtenerTodos();
    boolean existeUsuario(int id);
    boolean existeCorreo(String correo);
    void eliminar(int id);
}
