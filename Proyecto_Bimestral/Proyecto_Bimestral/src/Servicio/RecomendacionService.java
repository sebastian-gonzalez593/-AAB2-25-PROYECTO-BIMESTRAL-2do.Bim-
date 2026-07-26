package Servicio;

import DAO.*;
import Modelo.Contenido;
import java.util.*;
import java.util.stream.Collectors;

public class RecomendacionService implements IRecomendacionService {
    
    private final IFavoritoDAO favoritoDAO;
    private final IContenidoDAO contenidoDAO;
    
    public RecomendacionService() {
        this.favoritoDAO = new FavoritoDAO();
        this.contenidoDAO = new ContenidoDAO();
    }
    
    // Constructor para inyección de dependencias (DIP)
    public RecomendacionService(IFavoritoDAO favoritoDAO, IContenidoDAO contenidoDAO) {
        this.favoritoDAO = favoritoDAO;
        this.contenidoDAO = contenidoDAO;
    }
    
    @Override
    public List<Contenido> recomendar(int usuarioId) {
        try {
            // Obtener géneros preferidos del usuario
            List<String> generosPreferidos = obtenerGenerosPreferidos(usuarioId);
            
            if (generosPreferidos.isEmpty()) {
                // Si no tiene favoritos, devolver contenido popular (los más recientes)
                List<Contenido> todos = contenidoDAO.obtenerTodos();
                return todos.stream().limit(5).collect(Collectors.toList());
            }
            
            // Obtener IDs de favoritos actuales para excluirlos
            List<Contenido> favoritos = favoritoDAO.obtenerFavoritos(usuarioId);
            Set<Integer> idsFavoritos = favoritos.stream()
                    .map(Contenido::getId)
                    .collect(Collectors.toSet());
            
            // Buscar contenido de los géneros preferidos que no esté en favoritos
            List<Contenido> recomendaciones = new ArrayList<>();
            
            for (String genero : generosPreferidos) {
                List<Contenido> porGenero = contenidoDAO.buscarPorGenero(genero);
                for (Contenido c : porGenero) {
                    if (!idsFavoritos.contains(c.getId()) && !recomendaciones.contains(c)) {
                        recomendaciones.add(c);
                    }
                }
            }
            
            // Limitar a 10 recomendaciones
            return recomendaciones.stream().limit(10).collect(Collectors.toList());
            
        } catch (Exception e) {
            System.err.println("Error al generar recomendaciones: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    @Override
    public List<String> obtenerGenerosPreferidos(int usuarioId) {
        List<Contenido> favoritos = favoritoDAO.obtenerFavoritos(usuarioId);
        
        // Contar frecuencia de géneros
        Map<String, Long> conteoGeneros = favoritos.stream()
                .collect(Collectors.groupingBy(Contenido::getGenero, Collectors.counting()));
        
        // Ordenar por frecuencia descendente
        return conteoGeneros.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}
