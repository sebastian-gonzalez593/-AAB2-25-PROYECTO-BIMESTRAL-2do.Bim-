package Controlador;

import DAO.*;
import Entidad.Usuario;

import java.time.LocalDate;
import java.util.List;

public class ControladorUsuario {
    private final IUsuarioDAO usuarioDAO;
    private final ISuscripcionDAO suscripcionDAO;
    
    public ControladorUsuario() {
        this.usuarioDAO = new UsuarioDAO();
        this.suscripcionDAO = new SuscripcionDAO();
    }
    
    // Constructor para inyección de dependencias (DIP)
    public ControladorUsuario(IUsuarioDAO usuarioDAO, ISuscripcionDAO suscripcionDAO) {
        this.usuarioDAO = usuarioDAO;
        this.suscripcionDAO = suscripcionDAO;
    }
    
    public boolean registrarUsuario(String nombre, String correo) {
        try {
            if (!validarNombre(nombre) || !validarCorreo(correo)) {
                return false;
            }
            
            if (usuarioDAO.existeCorreo(correo)) {
                return false; // Correo ya registrado
            }
            
            Usuario usuario = new Usuario();
            usuario.setNombre(nombre);
            usuario.setCorreo(correo);
            usuario.setFechaRegistro(LocalDate.now().toString());
            
            usuarioDAO.insertar(usuario);
            return true;
        } catch (Exception e) {
            System.err.println("Error al registrar usuario: " + e.getMessage());
            return false;
        }
    }
    
    public Usuario obtenerUsuarioPorCorreo(String correo) {
        try {
            if (correo == null || correo.trim().isEmpty()) {
                return null;
            }
            return usuarioDAO.obtenerPorCorreo(correo);
        } catch (Exception e) {
            System.err.println("Error al obtener usuario: " + e.getMessage());
            return null;
        }
    }
    
    public Usuario obtenerUsuarioPorId(int id) {
        return usuarioDAO.obtenerPorId(id);
    }
    
    public List<Usuario> obtenerTodos() {
        return usuarioDAO.obtenerTodos();
    }
    
    public boolean eliminarUsuario(int id) {
        try {
            if (!usuarioDAO.existeUsuario(id)) {
                return false;
            }
            
            // No permitir eliminar si tiene suscripción activa
            if (suscripcionDAO.tieneActiva(id)) {
                return false;
            }
            
            usuarioDAO.eliminar(id);
            return true;
        } catch (Exception e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
            return false;
        }
    }
    
    public boolean tienesSuscripcionActiva(int usuarioId) {
        return suscripcionDAO.tieneActiva(usuarioId);
    }
    
    private boolean validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) return false;
        return nombre.length() >= 2 && nombre.length() <= 100;
    }
    
    private boolean validarCorreo(String correo) {
        if (correo == null || correo.trim().isEmpty()) return false;
        return correo.contains("@") && correo.contains(".");
    }
}
