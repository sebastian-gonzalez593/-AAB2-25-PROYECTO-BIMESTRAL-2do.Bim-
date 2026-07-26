package Util;

import java.sql.*;

public class ConexionSQLite {
    private static final String URL = "jdbc:sqlite:db/streamflow.db";
    
    public static Connection conectar() {
        try {
            Connection conn = DriverManager.getConnection(URL);
            
            // Para las llaves foraneas
            Statement stmt = conn.createStatement();
            stmt.execute("PRAGMA foreign_keys = ON;");
            
            return conn;
        } catch (SQLException e) {
            System.err.println("Error de conexión: " + e.getMessage());
            return null;
        }
    }
    
    public static void inicializarBaseDatos() {
        String sqlContenidos = "CREATE TABLE IF NOT EXISTS contenidos ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "tipo TEXT NOT NULL, "
                + "titulo TEXT NOT NULL, "
                + "genero TEXT NOT NULL, "
                + "duracion INTEGER NOT NULL, "
                + "calidad TEXT NOT NULL, "
                + "descripcion TEXT, "
                + "anioLanzamiento INTEGER, "
                + "director TEXT, "
                + "actorPrincipal TEXT, "
                + "temporadas INTEGER, "
                + "capitulos INTEGER, "
                + "enEmision INTEGER, "
                + "tema TEXT, "
                + "narrador TEXT)";
        
        String sqlUsuarios = "CREATE TABLE IF NOT EXISTS usuarios ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nombre TEXT NOT NULL, "
                + "correo TEXT NOT NULL UNIQUE, "
                + "fechaRegistro TEXT NOT NULL)";
        
        String sqlSuscripciones = "CREATE TABLE IF NOT EXISTS suscripciones ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "usuarioId INTEGER NOT NULL, "
                + "tipoPlan TEXT NOT NULL, "
                + "calidad TEXT NOT NULL, "
                + "costoMensual REAL NOT NULL, "
                + "fechaInicio TEXT NOT NULL, "
                + "activa INTEGER NOT NULL DEFAULT 1, "
                + "FOREIGN KEY (usuarioId) REFERENCES usuarios(id))";
        
        String sqlFavoritos = "CREATE TABLE IF NOT EXISTS favoritos ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "usuarioId INTEGER NOT NULL, "
                + "contenidoId INTEGER NOT NULL, "
                + "fechaAgregado TEXT NOT NULL, "
                + "FOREIGN KEY (usuarioId) REFERENCES usuarios(id), "
                + "FOREIGN KEY (contenidoId) REFERENCES contenidos(id))";
        
        try (Connection conn = conectar(); 
             Statement stmt = conn.createStatement()) {
            stmt.execute(sqlContenidos);
            stmt.execute(sqlUsuarios);
            stmt.execute(sqlSuscripciones);
            stmt.execute(sqlFavoritos);
            System.out.println("Base de datos inicializada correctamente.");
        } catch (SQLException e) {
            System.err.println("Error al inicializar la base de datos: " + e.getMessage());
        }
    }
}
