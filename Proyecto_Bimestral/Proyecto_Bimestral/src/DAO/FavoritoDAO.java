package DAO;

import Util.ConexionSQLite;
import Modelo.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FavoritoDAO implements IFavoritoDAO {
    
    private final IContenidoDAO contenidoDAO;
    
    public FavoritoDAO() {
        this.contenidoDAO = new ContenidoDAO();
    }
    
    @Override
    public void agregar(int usuarioId, int contenidoId) {
        String sql = "INSERT INTO favoritos (usuarioId, contenidoId, fechaAgregado) VALUES (?,?,?)";
        
        try (Connection conn = ConexionSQLite.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            ps.setInt(2, contenidoId);
            ps.setString(3, java.time.LocalDate.now().toString());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.err.println("Error al agregar favorito: " + ex.getMessage());
        }
    }
    
    @Override
    public List<Contenido> obtenerFavoritos(int usuarioId) {
        List<Contenido> favoritos = new ArrayList<>();
        String sql = "SELECT contenidoId FROM favoritos WHERE usuarioId = ?";
        
        try (Connection conn = ConexionSQLite.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int contenidoId = rs.getInt("contenidoId");
                    Contenido c = contenidoDAO.obtenerPorId(contenidoId);
                    if (c != null) {
                        favoritos.add(c);
                    }
                }
            }
        } catch (SQLException ex) {
            System.err.println("Error al obtener favoritos: " + ex.getMessage());
        }
        return favoritos;
    }
    
    @Override
    public boolean existeFavorito(int usuarioId, int contenidoId) {
        String sql = "SELECT 1 FROM favoritos WHERE usuarioId = ? AND contenidoId = ?";
        
        try (Connection conn = ConexionSQLite.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            ps.setInt(2, contenidoId);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException ex) {
            System.err.println("Error al verificar favorito: " + ex.getMessage());
            return false;
        }
    }
    
    @Override
    public void eliminar(int usuarioId, int contenidoId) {
        String sql = "DELETE FROM favoritos WHERE usuarioId = ? AND contenidoId = ?";
        
        try (Connection conn = ConexionSQLite.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            ps.setInt(2, contenidoId);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.err.println("Error al eliminar favorito: " + ex.getMessage());
        }
    }
}
