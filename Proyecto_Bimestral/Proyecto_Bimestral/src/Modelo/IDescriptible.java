package Modelo;

/**
 * Interfaz segregada (ISP) para contenido que puede describirse.
 * Separada de IReproducible para cumplir con Interface Segregation Principle.
 */
public interface IDescriptible {
    String obtenerDetalles();
}
