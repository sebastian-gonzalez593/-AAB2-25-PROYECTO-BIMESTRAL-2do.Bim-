package Servicio;

import Modelo.Contenido;
import java.util.List;

/**
 * Interfaz para el servicio de recomendaciones (DIP).
 * Segrega la responsabilidad de recomendaciones del servicio de suscripciones (ISP).
 */
public interface IRecomendacionService {
    List<Contenido> recomendar(int usuarioId);
    List<String> obtenerGenerosPreferidos(int usuarioId);
}
