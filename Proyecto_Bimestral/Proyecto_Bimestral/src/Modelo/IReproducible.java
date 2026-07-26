package Modelo;

/**
 * Interfaz segregada (ISP) para contenido que puede ser reproducido.
 * Separada de IDescriptible para cumplir con Interface Segregation Principle.
 */
public interface IReproducible {
    String reproducir();
}
