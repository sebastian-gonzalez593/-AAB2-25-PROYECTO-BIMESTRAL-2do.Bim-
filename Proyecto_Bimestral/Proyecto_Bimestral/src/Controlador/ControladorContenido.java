package Controlador;

import DAO.*;
import Modelo.*;

import java.util.List;

public class ControladorContenido {
    private final IContenidoDAO contenidoDAO;
    
    public ControladorContenido() {
        this.contenidoDAO = new ContenidoDAO();
    }
    
    // Constructor para inyección de dependencias (DIP)
    public ControladorContenido(IContenidoDAO contenidoDAO) {
        this.contenidoDAO = contenidoDAO;
    }
    
    public boolean agregarContenido(Contenido contenido) {
        try {
            if (!validarContenido(contenido)) {
                return false;
            }
            contenidoDAO.insertar(contenido);
            return true;
        } catch (Exception e) {
            System.err.println("Error al agregar contenido: " + e.getMessage());
            return false;
        }
    }
    
    public Contenido obtenerContenido(int id) {
        try {
            return contenidoDAO.obtenerPorId(id);
        } catch (Exception e) {
            System.err.println("Error al obtener contenido: " + e.getMessage());
            return null;
        }
    }
    
    public List<Contenido> obtenerTodos() {
        return contenidoDAO.obtenerTodos();
    }
    
    public List<Contenido> buscarPorGenero(String genero) {
        return contenidoDAO.buscarPorGenero(genero);
    }
    
    public List<Contenido> buscarPorTipo(String tipo) {
        return contenidoDAO.buscarPorTipo(tipo);
    }
    
    public boolean eliminarContenido(int id) {
        try {
            if (!contenidoDAO.existeContenido(id)) {
                return false;
            }
            contenidoDAO.eliminar(id);
            return true;
        } catch (Exception e) {
            System.err.println("Error al eliminar contenido: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Demuestra el polimorfismo: reproduce cualquier tipo de Contenido
     * sin importar la subclase concreta (LSP).
     */
    public String reproducirContenido(int id) {
        Contenido c = contenidoDAO.obtenerPorId(id);
        if (c != null) {
            return c.reproducir(); // Polimorfismo
        }
        return "Contenido no encontrado.";
    }
    
    public String obtenerDetallesContenido(int id) {
        Contenido c = contenidoDAO.obtenerPorId(id);
        if (c != null) {
            return c.obtenerDetalles(); // Polimorfismo
        }
        return "Contenido no encontrado.";
    }
    
    private boolean validarContenido(Contenido contenido) {
        if (contenido == null) return false;
        if (contenido.getTitulo() == null || contenido.getTitulo().trim().isEmpty()) return false;
        if (contenido.getGenero() == null || contenido.getGenero().trim().isEmpty()) return false;
        if (contenido.getDuracion() <= 0) return false;
        if (contenido.getCalidad() == null || contenido.getCalidad().trim().isEmpty()) return false;
        return true;
    }
}
