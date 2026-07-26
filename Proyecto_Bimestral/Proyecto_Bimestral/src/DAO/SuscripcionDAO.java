package DAO;

import Util.ConexionSQLite;
import Entidad.Suscripcion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SuscripcionDAO implements ISuscripcionDAO {
    
    @Override
    public void insertar(Suscripcion s) {
        String sql = "INSERT INTO suscripciones (usuarioId, tipoPlan, calidad, costoMensual, fechaInicio, activa) "
                + "VALUES (?,?,?,?,?,?)";
        
        try (Connection conn = ConexionSQLite.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, s.getUsuarioId());
            ps.setString(2, s.getTipoPlan());
            ps.setString(3, s.getCalidad());
            ps.setDouble(4, s.getCostoMensual());
            ps.setString(5, s.getFechaInicio());
            ps.setInt(6, s.isActiva() ? 1 : 0);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.err.println("Error al insertar suscripción: " + ex.getMessage());
        }
    }
    
    @Override
    public List<Suscripcion> obtenerPorUsuario(int usuarioId) {
        List<Suscripcion> lista = new ArrayList<>();
        String sql = "SELECT * FROM suscripciones WHERE usuarioId = ?";
        
        try (Connection conn = ConexionSQLite.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(construirSuscripcion(rs));
                }
            }
        } catch (SQLException ex) {
            System.err.println("Error al obtener suscripciones: " + ex.getMessage());
        }
        return lista;
    }
    
    @Override
    public Suscripcion obtenerActivaPorUsuario(int usuarioId) {
        String sql = "SELECT * FROM suscripciones WHERE usuarioId = ? AND activa = 1";
        
        try (Connection conn = ConexionSQLite.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return construirSuscripcion(rs);
                }
            }
        } catch (SQLException ex) {
            System.err.println("Error al obtener suscripción activa: " + ex.getMessage());
        }
        return null;
    }
    
    @Override
    public boolean tieneActiva(int usuarioId) {
        String sql = "SELECT 1 FROM suscripciones WHERE usuarioId = ? AND activa = 1";
        
        try (Connection conn = ConexionSQLite.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException ex) {
            System.err.println("Error al verificar suscripción activa: " + ex.getMessage());
            return false;
        }
    }
    
    @Override
    public void desactivar(int suscripcionId) {
        String sql = "UPDATE suscripciones SET activa = 0 WHERE id = ?";
        
        try (Connection conn = ConexionSQLite.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, suscripcionId);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.err.println("Error al desactivar suscripción: " + ex.getMessage());
        }
    }
    
    private Suscripcion construirSuscripcion(ResultSet rs) throws SQLException {
        Suscripcion s = new Suscripcion();
        s.setId(rs.getInt("id"));
        s.setUsuarioId(rs.getInt("usuarioId"));
        s.setTipoPlan(rs.getString("tipoPlan"));
        s.setCalidad(rs.getString("calidad"));
        s.setCostoMensual(rs.getDouble("costoMensual"));
        s.setFechaInicio(rs.getString("fechaInicio"));
        s.setActiva(rs.getInt("activa") == 1);
        return s;
    }
}
