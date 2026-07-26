package Controlador;

import DAO.*;
import Entidad.Suscripcion;
import Modelo.Contenido;
import Servicio.*;

import java.util.List;

public class ControladorSuscripcion {
    private final ISuscripcionService suscripcionService;
    private final IRecomendacionService recomendacionService;
    private final IFavoritoDAO favoritoDAO;
    private final IContenidoDAO contenidoDAO;
    private final IUsuarioDAO usuarioDAO;
    
    public ControladorSuscripcion() {
        this.suscripcionService = new SuscripcionService();
        this.recomendacionService = new RecomendacionService();
        this.favoritoDAO = new FavoritoDAO();
        this.contenidoDAO = new ContenidoDAO();
        this.usuarioDAO = new UsuarioDAO();
    }
    
    // Constructor para inyección de dependencias (DIP)
    public ControladorSuscripcion(ISuscripcionService suscripcionService,
                                   IRecomendacionService recomendacionService,
                                   IFavoritoDAO favoritoDAO,
                                   IContenidoDAO contenidoDAO,
                                   IUsuarioDAO usuarioDAO) {
        this.suscripcionService = suscripcionService;
        this.recomendacionService = recomendacionService;
        this.favoritoDAO = favoritoDAO;
        this.contenidoDAO = contenidoDAO;
        this.usuarioDAO = usuarioDAO;
    }
    
    // === SUSCRIPCIONES ===
    
    public int suscribir(int usuarioId, String tipoPlan) {
        return suscripcionService.suscribir(usuarioId, tipoPlan);
    }
    
    public boolean cancelarSuscripcion(int usuarioId) {
        return suscripcionService.cancelar(usuarioId);
    }
    
    public Suscripcion obtenerSuscripcionActiva(int usuarioId) {
        return suscripcionService.obtenerSuscripcionActiva(usuarioId);
    }
    
    public double calcularCosto(String tipoPlan) {
        return suscripcionService.calcularCosto(tipoPlan);
    }
    
    public String obtenerCalidadPorPlan(String tipoPlan) {
        return suscripcionService.obtenerCalidadPorPlan(tipoPlan);
    }
    
    // === FAVORITOS ===
    
    public boolean agregarFavorito(int usuarioId, int contenidoId) {
        try {
            if (!usuarioDAO.existeUsuario(usuarioId)) {
                return false;
            }
            if (!contenidoDAO.existeContenido(contenidoId)) {
                return false;
            }
            if (favoritoDAO.existeFavorito(usuarioId, contenidoId)) {
                return false; // Ya es favorito
            }
            favoritoDAO.agregar(usuarioId, contenidoId);
            return true;
        } catch (Exception e) {
            System.err.println("Error al agregar favorito: " + e.getMessage());
            return false;
        }
    }
    
    public List<Contenido> obtenerFavoritos(int usuarioId) {
        return favoritoDAO.obtenerFavoritos(usuarioId);
    }
    
    public boolean eliminarFavorito(int usuarioId, int contenidoId) {
        try {
            if (!favoritoDAO.existeFavorito(usuarioId, contenidoId)) {
                return false;
            }
            favoritoDAO.eliminar(usuarioId, contenidoId);
            return true;
        } catch (Exception e) {
            System.err.println("Error al eliminar favorito: " + e.getMessage());
            return false;
        }
    }
    
    // === RECOMENDACIONES ===
    
    public List<Contenido> obtenerRecomendaciones(int usuarioId) {
        return recomendacionService.recomendar(usuarioId);
    }
    
    public List<String> obtenerGenerosPreferidos(int usuarioId) {
        return recomendacionService.obtenerGenerosPreferidos(usuarioId);
    }
}
