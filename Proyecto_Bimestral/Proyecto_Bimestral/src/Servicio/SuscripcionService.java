package Servicio;

import DAO.*;
import Entidad.Suscripcion;
import Utilidades.Constantes;
import java.time.LocalDate;

public class SuscripcionService implements ISuscripcionService {
    
    private final ISuscripcionDAO suscripcionDAO;
    private final IUsuarioDAO usuarioDAO;
    
    // Códigos de resultado
    public static final int EXITO = 0;
    public static final int ERROR_USUARIO_NO_EXISTE = 1;
    public static final int ERROR_YA_TIENE_SUSCRIPCION = 2;
    public static final int ERROR_PLAN_INVALIDO = 3;
    public static final int ERROR_GENERAL = 4;
    
    public SuscripcionService() {
        this.suscripcionDAO = new SuscripcionDAO();
        this.usuarioDAO = new UsuarioDAO();
    }
    
    // Constructor para inyección de dependencias (DIP)
    public SuscripcionService(ISuscripcionDAO suscripcionDAO, IUsuarioDAO usuarioDAO) {
        this.suscripcionDAO = suscripcionDAO;
        this.usuarioDAO = usuarioDAO;
    }
    
    @Override
    public double calcularCosto(String tipoPlan) {
        double precioBase;
        
        switch (tipoPlan) {
            case "Basico" -> precioBase = Constantes.PRECIO_BASICO;
            case "Estandar" -> precioBase = Constantes.PRECIO_ESTANDAR;
            case "Premium" -> precioBase = Constantes.PRECIO_PREMIUM;
            default -> {
                return 0;
            }
        }
        
        double iva = precioBase * Constantes.IVA;
        return precioBase + iva;
    }
    
    @Override
    public String obtenerCalidadPorPlan(String tipoPlan) {
        return switch (tipoPlan) {
            case "Basico" -> Constantes.CALIDAD_SD;
            case "Estandar" -> Constantes.CALIDAD_HD;
            case "Premium" -> Constantes.CALIDAD_4K;
            default -> Constantes.CALIDAD_SD;
        };
    }
    
    @Override
    public int suscribir(int usuarioId, String tipoPlan) {
        try {
            // Validar que el usuario existe
            if (!usuarioDAO.existeUsuario(usuarioId)) {
                return ERROR_USUARIO_NO_EXISTE;
            }
            
            // Validar que no tenga suscripción activa
            if (suscripcionDAO.tieneActiva(usuarioId)) {
                return ERROR_YA_TIENE_SUSCRIPCION;
            }
            
            // Validar tipo de plan
            double costo = calcularCosto(tipoPlan);
            if (costo == 0) {
                return ERROR_PLAN_INVALIDO;
            }
            
            // Crear suscripción
            Suscripcion suscripcion = new Suscripcion();
            suscripcion.setUsuarioId(usuarioId);
            suscripcion.setTipoPlan(tipoPlan);
            suscripcion.setCalidad(obtenerCalidadPorPlan(tipoPlan));
            suscripcion.setCostoMensual(costo);
            suscripcion.setFechaInicio(LocalDate.now().toString());
            suscripcion.setActiva(true);
            
            suscripcionDAO.insertar(suscripcion);
            return EXITO;
            
        } catch (Exception e) {
            System.err.println("Error al suscribir: " + e.getMessage());
            return ERROR_GENERAL;
        }
    }
    
    @Override
    public boolean cancelar(int usuarioId) {
        try {
            Suscripcion activa = suscripcionDAO.obtenerActivaPorUsuario(usuarioId);
            if (activa == null) {
                return false;
            }
            suscripcionDAO.desactivar(activa.getId());
            return true;
        } catch (Exception e) {
            System.err.println("Error al cancelar suscripción: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public Suscripcion obtenerSuscripcionActiva(int usuarioId) {
        return suscripcionDAO.obtenerActivaPorUsuario(usuarioId);
    }
}
