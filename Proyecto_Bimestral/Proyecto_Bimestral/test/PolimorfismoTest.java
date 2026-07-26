package test;

import Modelo.*;
import org.junit.jupiter.api.*;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests para validar el comportamiento polimórfico de las clases de contenido.
 * Verifica que reproducir() y obtenerDetalles() funcionan correctamente
 * para cada subtipo (LSP - Principio de Sustitución de Liskov).
 */
public class PolimorfismoTest {
    
    private Pelicula pelicula;
    private Serie serie;
    private Documental documental;
    
    @BeforeEach
    void setUp() {
        pelicula = new Pelicula("Interstellar", "Ciencia", 169, "4K",
                "Exploración espacial para salvar la humanidad", 2014,
                "Christopher Nolan", "Matthew McConaughey");
        
        serie = new Serie("Stranger Things", "Terror", 50, "HD",
                "Eventos sobrenaturales en un pueblo pequeño", 2016,
                4, 34, true);
        
        documental = new Documental("Cosmos", "Ciencia", 60, "HD",
                "Exploración del universo", 2014,
                "Astrofísica", "Neil deGrasse Tyson");
    }
    
    @Test
    @DisplayName("Test reproducir() en Película retorna mensaje correcto")
    void testReproducirPelicula() {
        String resultado = pelicula.reproducir();
        
        assertNotNull(resultado);
        assertTrue(resultado.contains("Interstellar"), "Debe contener el título");
        assertTrue(resultado.contains("Christopher Nolan"), "Debe contener el director");
        assertTrue(resultado.contains("4K"), "Debe contener la calidad");
        assertTrue(resultado.contains("película"), "Debe mencionar que es una película");
    }
    
    @Test
    @DisplayName("Test reproducir() en Serie retorna mensaje correcto")
    void testReproducirSerie() {
        String resultado = serie.reproducir();
        
        assertNotNull(resultado);
        assertTrue(resultado.contains("Stranger Things"), "Debe contener el título");
        assertTrue(resultado.contains("4"), "Debe contener el número de temporadas");
        assertTrue(resultado.contains("HD"), "Debe contener la calidad");
        assertTrue(resultado.contains("serie"), "Debe mencionar que es una serie");
    }
    
    @Test
    @DisplayName("Test reproducir() en Documental retorna mensaje correcto")
    void testReproducirDocumental() {
        String resultado = documental.reproducir();
        
        assertNotNull(resultado);
        assertTrue(resultado.contains("Cosmos"), "Debe contener el título");
        assertTrue(resultado.contains("Neil deGrasse Tyson"), "Debe contener el narrador");
        assertTrue(resultado.contains("HD"), "Debe contener la calidad");
        assertTrue(resultado.contains("documental"), "Debe mencionar que es un documental");
    }
    
    @Test
    @DisplayName("Test obtenerDetalles() retorna información diferente por tipo")
    void testObtenerDetallesDiferentes() {
        String detallesPelicula = pelicula.obtenerDetalles();
        String detallesSerie = serie.obtenerDetalles();
        String detallesdocumental = documental.obtenerDetalles();
        
        // Los detalles deben ser diferentes entre sí
        assertNotEquals(detallesPelicula, detallesSerie);
        assertNotEquals(detallesSerie, detallesdocumental);
        assertNotEquals(detallesPelicula, detallesdocumental);
        
        // Cada uno debe contener información específica de su tipo
        assertTrue(detallesPelicula.contains("Director"));
        assertTrue(detallesSerie.contains("Temporadas"));
        assertTrue(detallesdocumental.contains("Narrador"));
    }
    
    @Test
    @DisplayName("Test listado polimórfico de favoritos funciona (LSP)")
    void testListadoPolimorficoDeFavoritos() {
        // Crear lista polimórfica (como lo haría el listado de favoritos)
        List<Contenido> favoritos = new ArrayList<>();
        favoritos.add(pelicula);
        favoritos.add(serie);
        favoritos.add(documental);
        
        // Iterar polimórficamente - LSP garantiza que funcione sin problemas
        assertEquals(3, favoritos.size());
        
        for (Contenido c : favoritos) {
            // Cada contenido puede reproducirse sin importar su tipo concreto
            String reproduccion = c.reproducir();
            assertNotNull(reproduccion, "reproducir() no debe retornar null");
            assertFalse(reproduccion.isEmpty(), "reproducir() no debe retornar cadena vacía");
            
            // Cada contenido puede dar sus detalles
            String detalles = c.obtenerDetalles();
            assertNotNull(detalles, "obtenerDetalles() no debe retornar null");
            assertFalse(detalles.isEmpty(), "obtenerDetalles() no debe retornar cadena vacía");
            
            // Todos tienen tipo definido
            assertNotNull(c.getTipo());
            assertNotNull(c.getTitulo());
            assertNotNull(c.getGenero());
        }
    }
    
    @Test
    @DisplayName("Test definirTipo() retorna tipo correcto para cada subclase")
    void testDefinirTipo() {
        assertEquals("Pelicula", pelicula.getTipo());
        assertEquals("Serie", serie.getTipo());
        assertEquals("Documental", documental.getTipo());
    }
    
    @Test
    @DisplayName("Test todas las subclases implementan IReproducible")
    void testImplementanIReproducible() {
        assertInstanceOf(IReproducible.class, pelicula);
        assertInstanceOf(IReproducible.class, serie);
        assertInstanceOf(IReproducible.class, documental);
    }
    
    @Test
    @DisplayName("Test todas las subclases implementan IDescriptible")
    void testImplementanIDescriptible() {
        assertInstanceOf(IDescriptible.class, pelicula);
        assertInstanceOf(IDescriptible.class, serie);
        assertInstanceOf(IDescriptible.class, documental);
    }
    
    @Test
    @DisplayName("Test getters funcionan correctamente en Película")
    void testGettersPelicula() {
        assertEquals("Interstellar", pelicula.getTitulo());
        assertEquals("Ciencia", pelicula.getGenero());
        assertEquals(169, pelicula.getDuracion());
        assertEquals("4K", pelicula.getCalidad());
        assertEquals(2014, pelicula.getAnioLanzamiento());
        assertEquals("Christopher Nolan", pelicula.getDirector());
        assertEquals("Matthew McConaughey", pelicula.getActorPrincipal());
    }
    
    @Test
    @DisplayName("Test getters funcionan correctamente en Serie")
    void testGettersSerie() {
        assertEquals("Stranger Things", serie.getTitulo());
        assertEquals(4, serie.getTemporadas());
        assertEquals(34, serie.getCapitulos());
        assertTrue(serie.isEnEmision());
    }
    
    @Test
    @DisplayName("Test getters funcionan correctamente en Documental")
    void testGettersDocumental() {
        assertEquals("Cosmos", documental.getTitulo());
        assertEquals("Astrofísica", documental.getTema());
        assertEquals("Neil deGrasse Tyson", documental.getNarrador());
    }
}
