package Principal;

import Controlador.ControladorVista;
import Util.ConexionSQLite;

public class Main {
    public static void main(String[] args) {
        // Inicializar la base de datos (crear tablas si no existen)
        ConexionSQLite.inicializarBaseDatos();
        
        // Ejecutar la aplicacion por consola
        ControladorVista controlador = new ControladorVista();
        controlador.iniciar();
    }
}
