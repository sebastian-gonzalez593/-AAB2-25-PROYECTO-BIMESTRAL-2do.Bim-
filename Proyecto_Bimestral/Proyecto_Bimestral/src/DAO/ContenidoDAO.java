package DAO;

import Util.ConexionSQLite;
import Modelo.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContenidoDAO implements IContenidoDAO {
    
    @Override
    public void insertar(Contenido c) {
        String sql = "INSERT INTO contenidos (tipo, titulo, genero, duracion, calidad, "
                + "descripcion, anioLanzamiento, director, actorPrincipal, temporadas, "
                + "capitulos, enEmision, tema, narrador) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        
        try (Connection conn = ConexionSQLite.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            // Campos comunes
            ps.setString(1, c.getTipo());
            ps.setString(2, c.getTitulo());
            ps.setString(3, c.getGenero());
            ps.setInt(4, c.getDuracion());
            ps.setString(5, c.getCalidad());
            ps.setString(6, c.getDescripcion());
            ps.setInt(7, c.getAnioLanzamiento());
            
            // Campos específicos según tipo
            switch (c.getTipo()) {
                case "Pelicula" -> {
                    Pelicula p = (Pelicula) c;
                    ps.setString(8, p.getDirector());
                    ps.setString(9, p.getActorPrincipal());
                    ps.setNull(10, Types.INTEGER);
                    ps.setNull(11, Types.INTEGER);
                    ps.setNull(12, Types.INTEGER);
                    ps.setNull(13, Types.VARCHAR);
                    ps.setNull(14, Types.VARCHAR);
                }
                case "Serie" -> {
                    Serie s = (Serie) c;
                    ps.setNull(8, Types.VARCHAR);
                    ps.setNull(9, Types.VARCHAR);
                    ps.setInt(10, s.getTemporadas());
                    ps.setInt(11, s.getCapitulos());
                    ps.setInt(12, s.isEnEmision() ? 1 : 0);
                    ps.setNull(13, Types.VARCHAR);
                    ps.setNull(14, Types.VARCHAR);
                }
                case "Documental" -> {
                    Documental d = (Documental) c;
                    ps.setNull(8, Types.VARCHAR);
                    ps.setNull(9, Types.VARCHAR);
                    ps.setNull(10, Types.INTEGER);
                    ps.setNull(11, Types.INTEGER);
                    ps.setNull(12, Types.INTEGER);
                    ps.setString(13, d.getTema());
                    ps.setString(14, d.getNarrador());
                }
                default -> {
                    for (int i = 8; i <= 14; i++) {
                        ps.setNull(i, Types.VARCHAR);
                    }
                }
            }
            
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.err.println("Error al insertar contenido: " + ex.getMessage());
        }
    }
    
    @Override
    public Contenido obtenerPorId(int id) {
        String sql = "SELECT * FROM contenidos WHERE id = ?";
        
        try (Connection conn = ConexionSQLite.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return construirContenido(rs);
                }
            }
        } catch (SQLException ex) {
            System.err.println("Error al obtener contenido: " + ex.getMessage());
        }
        return null;
    }
    
    @Override
    public List<Contenido> obtenerTodos() {
        List<Contenido> lista = new ArrayList<>();
        String sql = "SELECT * FROM contenidos";
        
        try (Connection conn = ConexionSQLite.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Contenido c = construirContenido(rs);
                if (c != null) {
                    lista.add(c);
                }
            }
        } catch (SQLException ex) {
            System.err.println("Error al obtener contenidos: " + ex.getMessage());
        }
        return lista;
    }
    
    @Override
    public List<Contenido> buscarPorGenero(String genero) {
        List<Contenido> lista = new ArrayList<>();
        String sql = "SELECT * FROM contenidos WHERE genero = ?";
        
        try (Connection conn = ConexionSQLite.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, genero);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Contenido c = construirContenido(rs);
                    if (c != null) {
                        lista.add(c);
                    }
                }
            }
        } catch (SQLException ex) {
            System.err.println("Error al buscar por género: " + ex.getMessage());
        }
        return lista;
    }
    
    @Override
    public List<Contenido> buscarPorTipo(String tipo) {
        List<Contenido> lista = new ArrayList<>();
        String sql = "SELECT * FROM contenidos WHERE tipo = ?";
        
        try (Connection conn = ConexionSQLite.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tipo);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Contenido c = construirContenido(rs);
                    if (c != null) {
                        lista.add(c);
                    }
                }
            }
        } catch (SQLException ex) {
            System.err.println("Error al buscar por tipo: " + ex.getMessage());
        }
        return lista;
    }
    
    @Override
    public boolean existeContenido(int id) {
        String sql = "SELECT 1 FROM contenidos WHERE id = ?";
        
        try (Connection conn = ConexionSQLite.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException ex) {
            System.err.println("Error al verificar contenido: " + ex.getMessage());
            return false;
        }
    }
    
    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM contenidos WHERE id = ?";
        
        try (Connection conn = ConexionSQLite.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.err.println("Error al eliminar contenido: " + ex.getMessage());
        }
    }
    
    /**
     * Método factory que reconstruye el objeto polimórfico desde el ResultSet.
     * Aplica LSP: retorna el subtipo correcto de Contenido.
     */
    private Contenido construirContenido(ResultSet rs) throws SQLException {
        String tipo = rs.getString("tipo");
        String titulo = rs.getString("titulo");
        String genero = rs.getString("genero");
        int duracion = rs.getInt("duracion");
        String calidad = rs.getString("calidad");
        String descripcion = rs.getString("descripcion");
        int anio = rs.getInt("anioLanzamiento");
        int id = rs.getInt("id");
        
        Contenido contenido = null;
        
        switch (tipo) {
            case "Pelicula" -> {
                contenido = new Pelicula(titulo, genero, duracion, calidad, descripcion, anio,
                        rs.getString("director"), rs.getString("actorPrincipal"));
            }
            case "Serie" -> {
                contenido = new Serie(titulo, genero, duracion, calidad, descripcion, anio,
                        rs.getInt("temporadas"), rs.getInt("capitulos"),
                        rs.getInt("enEmision") == 1);
            }
            case "Documental" -> {
                contenido = new Documental(titulo, genero, duracion, calidad, descripcion, anio,
                        rs.getString("tema"), rs.getString("narrador"));
            }
        }
        
        if (contenido != null) {
            contenido.setId(id);
        }
        
        return contenido;
    }
}
