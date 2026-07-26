package Servicio;

import Entidad.Suscripcion;

/**
 * Interfaz para el servicio de suscripciones (DIP).
 * Los controladores dependen de esta interfaz, no de la implementación.
 */
public interface ISuscripcionService {
    double calcularCosto(String tipoPlan);
    String obtenerCalidadPorPlan(String tipoPlan);
    int suscribir(int usuarioId, String tipoPlan);
    boolean cancelar(int usuarioId);
    Suscripcion obtenerSuscripcionActiva(int usuarioId);
}
