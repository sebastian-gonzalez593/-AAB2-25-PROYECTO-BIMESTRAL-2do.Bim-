package test;

import DAO.ContenidoDAO;
import DAO.IContenidoDAO;
import Modelo.*;
import Util.ConexionSQLite;
import org.junit.jupiter.api.*;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests de persistencia para ContenidoDAO.
 * Valida la inserción, obtención, búsqueda y eliminación correcta en SQLite.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ContenidoDAOTest {
    
    private static IContenidoDAO contenidoDAO;
    
    @BeforeAll
    static void setUp() {
        // Inicializar la base de datos de pruebas
        ConexionSQLite.inicializarBaseDatos();
        contenidoDAO = new ContenidoDAO();
    }
    
    @Test
    @Order(1)
    @DisplayName("Test insertar y obtener Película")
    void testInsertarYObtenerPelicula() {
        Pelicula pelicula = new Pelicula("Inception", "Ciencia", 148, "4K",
                "Un ladrón que roba secretos corporativos", 2010,
                "Christopher Nolan", "Leonardo DiCaprio");
        
        contenidoDAO.insertar(pelicula);
        
        // Obtener todos y verificar que se insertó
        List<Contenido> todos = contenidoDAO.obtenerTodos();
        assertFalse(todos.isEmpty(), "La lista no debe estar vacía después de insertar");
        
        // Verificar que el último insertado es una Película
        Contenido ultimo = todos.get(todos.size() - 1);
        assertEquals("Pelicula", ultimo.getTipo());
        assertEquals("Inception", ultimo.getTitulo());
        assertEquals("Ciencia", ultimo.getGenero());
        assertEquals(148, ultimo.getDuracion());
        assertEquals("4K", ultimo.getCalidad());
        
        // Verificar que es instancia de Pelicula (polimorfismo en persistencia)
        assertInstanceOf(Pelicula.class, ultimo);
        Pelicula recuperada = (Pelicula) ultimo;
        assertEquals("Christopher Nolan", recuperada.getDirector());
        assertEquals("Leonardo DiCaprio", recuperada.getActorPrincipal());
    }
    
    @Test
    @Order(2)
    @DisplayName("Test insertar y obtener Serie")
    void testInsertarYObtenerSerie() {
        Serie serie = new Serie("Breaking Bad", "Drama", 47, "HD",
                "Un profesor de química se convierte en criminal", 2008,
                5, 62, false);
        
        contenidoDAO.insertar(serie);
        
        List<Contenido> todos = contenidoDAO.obtenerTodos();
        Contenido ultimo = todos.get(todos.size() - 1);
        
        assertEquals("Serie", ultimo.getTipo());
        assertEquals("Breaking Bad", ultimo.getTitulo());
        
        assertInstanceOf(Serie.class, ultimo);
        Serie recuperada = (Serie) ultimo;
        assertEquals(5, recuperada.getTemporadas());
        assertEquals(62, recuperada.getCapitulos());
        assertFalse(recuperada.isEnEmision());
    }
    
    @Test
    @Order(3)
    @DisplayName("Test insertar y obtener Documental")
    void testInsertarYObtenerDocumental() {
        Documental documental = new Documental("Planet Earth", "Ciencia", 50, "4K",
                "Exploración de la naturaleza", 2006,
                "Naturaleza", "David Attenborough");
        
        contenidoDAO.insertar(documental);
        
        List<Contenido> todos = contenidoDAO.obtenerTodos();
        Contenido ultimo = todos.get(todos.size() - 1);
        
        assertEquals("Documental", ultimo.getTipo());
        assertInstanceOf(Documental.class, ultimo);
        Documental recuperado = (Documental) ultimo;
        assertEquals("Naturaleza", recuperado.getTema());
        assertEquals("David Attenborough", recuperado.getNarrador());
    }
    
    @Test
    @Order(4)
    @DisplayName("Test buscar por género")
    void testBuscarPorGenero() {
        List<Contenido> ciencia = contenidoDAO.buscarPorGenero("Ciencia");
        assertFalse(ciencia.isEmpty(), "Debe haber contenido de género Ciencia");
        
        for (Contenido c : ciencia) {
            assertEquals("Ciencia", c.getGenero());
        }
    }
    
    @Test
    @Order(5)
    @DisplayName("Test buscar por tipo")
    void testBuscarPorTipo() {
        List<Contenido> peliculas = contenidoDAO.buscarPorTipo("Pelicula");
        assertFalse(peliculas.isEmpty(), "Debe haber películas");
        
        for (Contenido c : peliculas) {
            assertInstanceOf(Pelicula.class, c);
        }
    }
    
    @Test
    @Order(6)
    @DisplayName("Test eliminar contenido")
    void testEliminarContenido() {
        // Insertar un contenido para luego eliminarlo
        Pelicula temp = new Pelicula("Temporal", "Accion", 90, "SD",
                "Película temporal para test", 2024,
                "Director Test", "Actor Test");
        
        contenidoDAO.insertar(temp);
        
        List<Contenido> todos = contenidoDAO.obtenerTodos();
        int idUltimo = todos.get(todos.size() - 1).getId();
        
        assertTrue(contenidoDAO.existeContenido(idUltimo));
        contenidoDAO.eliminar(idUltimo);
        assertFalse(contenidoDAO.existeContenido(idUltimo));
    }
    
    @Test
    @Order(7)
    @DisplayName("Test obtener contenido por ID")
    void testObtenerPorId() {
        List<Contenido> todos = contenidoDAO.obtenerTodos();
        if (!todos.isEmpty()) {
            int id = todos.get(0).getId();
            Contenido c = contenidoDAO.obtenerPorId(id);
            assertNotNull(c);
            assertEquals(id, c.getId());
        }
    }
    
    @Test
    @Order(8)
    @DisplayName("Test obtener contenido inexistente retorna null")
    void testObtenerInexistente() {
        Contenido c = contenidoDAO.obtenerPorId(99999);
        assertNull(c);
    }
}
