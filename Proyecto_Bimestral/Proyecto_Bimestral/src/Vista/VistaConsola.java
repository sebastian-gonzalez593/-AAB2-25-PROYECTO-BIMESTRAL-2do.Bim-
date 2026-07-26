package Vista;

import Modelo.Contenido;
import Entidad.Usuario;
import Entidad.Suscripcion;
import java.util.List;
import java.util.Scanner;

/**
 * Clase Vista que maneja toda la interacción con el usuario por consola.
 * SRP: Solo se encarga de la presentación (entrada/salida).
 */
public class VistaConsola {
    
    private final Scanner scanner;
    
    public VistaConsola() {
        this.scanner = new Scanner(System.in);
    }
    
    // ======================== MENÚS ========================
    
    public int mostrarMenuPrincipal() {
        System.out.println("\n+----------------------------------------------+");
        System.out.println("|   STREAMFLOW - GESTION DE CONTENIDO          |");
        System.out.println("+----------------------------------------------+");
        System.out.println("|  1. Contenido (Peliculas, Series, Docs)      |");
        System.out.println("|  2. Usuarios                                 |");
        System.out.println("|  3. Suscripciones                            |");
        System.out.println("|  4. Favoritos y Recomendaciones              |");
        System.out.println("|  0. Salir                                    |");
        System.out.println("+----------------------------------------------+");
        return leerEntero("Seleccione una opcion: ");
    }
    
    public int mostrarMenuContenido() {
        System.out.println("\n-- GESTIONAR CONTENIDO --");
        System.out.println("1. Agregar contenido");
        System.out.println("2. Listar todo el contenido");
        System.out.println("3. Buscar por genero");
        System.out.println("4. Ver detalles de un contenido");
        System.out.println("5. Reproducir contenido");
        System.out.println("6. Eliminar contenido");
        System.out.println("0. Volver al menu principal");
        return leerEntero("Seleccione: ");
    }
    
    public int mostrarMenuUsuarios() {
        System.out.println("\n-- GESTIONAR USUARIOS --");
        System.out.println("1. Registrar usuario");
        System.out.println("2. Consultar usuario por correo");
        System.out.println("3. Listar todos los usuarios");
        System.out.println("4. Eliminar usuario");
        System.out.println("0. Volver al menu principal");
        return leerEntero("Seleccione: ");
    }
    
    public int mostrarMenuSuscripciones() {
        System.out.println("\n-- GESTIONAR SUSCRIPCIONES --");
        System.out.println("1. Nueva suscripcion");
        System.out.println("2. Ver suscripcion activa");
        System.out.println("3. Cancelar suscripcion");
        System.out.println("0. Volver al menu principal");
        return leerEntero("Seleccione: ");
    }
    
    public int mostrarMenuFavoritos() {
        System.out.println("\n-- FAVORITOS Y RECOMENDACIONES --");
        System.out.println("1. Agregar contenido a favoritos");
        System.out.println("2. Ver favoritos de un usuario");
        System.out.println("3. Eliminar favorito");
        System.out.println("4. Ver recomendaciones");
        System.out.println("0. Volver al menu principal");
        return leerEntero("Seleccione: ");
    }
    
    // ======================== FORMULARIOS DE ENTRADA ========================
    
    public int pedirTipoContenido() {
        System.out.println("\n-- AGREGAR NUEVO CONTENIDO --");
        System.out.println("Tipo de contenido:");
        System.out.println("1. Pelicula");
        System.out.println("2. Serie");
        System.out.println("3. Documental");
        return leerEntero("Seleccione tipo: ");
    }
    
    public String pedirTitulo() {
        return leerTexto("Titulo: ");
    }
    
    public String pedirGenero() {
        String[] generos = {"Accion", "Drama", "Comedia", "Terror", "Ciencia", "Historia", "Romance", "Aventura"};
        System.out.println("Generos disponibles:");
        for (int i = 0; i < generos.length; i++) {
            System.out.println("  " + (i + 1) + ". " + generos[i]);
        }
        int opcion = leerEntero("Seleccione genero: ");
        if (opcion >= 1 && opcion <= generos.length) {
            return generos[opcion - 1];
        }
        return "Accion";
    }
    
    public int pedirDuracion() {
        return leerEntero("Duracion (minutos): ");
    }
    
    public String pedirCalidad() {
        System.out.println("Calidad: 1. 4K   2. HD   3. SD");
        int opcion = leerEntero("Seleccione calidad: ");
        return switch (opcion) {
            case 1 -> "4K";
            case 2 -> "HD";
            case 3 -> "SD";
            default -> "HD";
        };
    }
    
    public String pedirDescripcion() {
        return leerTexto("Descripcion: ");
    }
    
    public int pedirAnio() {
        return leerEntero("Anio de lanzamiento: ");
    }
    
    public String pedirDirector() {
        return leerTexto("Director: ");
    }
    
    public String pedirActorPrincipal() {
        return leerTexto("Actor principal: ");
    }
    
    public int pedirTemporadas() {
        return leerEntero("Numero de temporadas: ");
    }
    
    public int pedirCapitulos() {
        return leerEntero("Numero de capitulos: ");
    }
    
    public boolean pedirEnEmision() {
        String respuesta = leerTexto("En emision? (s/n): ");
        return respuesta.equalsIgnoreCase("s");
    }
    
    public String pedirTema() {
        return leerTexto("Tema: ");
    }
    
    public String pedirNarrador() {
        return leerTexto("Narrador: ");
    }
    
    public String pedirNombre() {
        return leerTexto("Nombre: ");
    }
    
    public String pedirCorreo() {
        return leerTexto("Correo del usuario: ");
    }
    
    public String pedirCorreoParaRegistro() {
        return leerTexto("Correo: ");
    }
    
    public int pedirId(String entidad) {
        return leerEntero("Ingrese el ID del " + entidad + ": ");
    }
    
    public int pedirPlan(double costoBasico, double costoEstandar, double costoPremium) {
        System.out.println("\nPlanes disponibles:");
        System.out.println("  1. Basico  (SD)  - $" + String.format("%.2f", costoBasico));
        System.out.println("  2. Estandar (HD) - $" + String.format("%.2f", costoEstandar));
        System.out.println("  3. Premium (4K)  - $" + String.format("%.2f", costoPremium));
        System.out.println("  (Precios incluyen IVA del 15%)");
        return leerEntero("Seleccione plan: ");
    }
    
    public boolean confirmar(String mensaje) {
        String respuesta = leerTexto(mensaje + " (s/n): ");
        return respuesta.equalsIgnoreCase("s");
    }
    
    // ======================== MOSTRAR DATOS ========================
    
    public void mostrarListaContenido(List<Contenido> contenidos) {
        if (contenidos.isEmpty()) {
            System.out.println("\nNo hay contenido registrado.");
            return;
        }
        
        System.out.println("\n-- CATALOGO DE CONTENIDO --");
        System.out.printf("%-5s %-14s %-30s %-12s %-8s %-7s %-6s%n",
                "ID", "Tipo", "Titulo", "Genero", "Duracion", "Calidad", "Anio");
        System.out.println("-".repeat(85));
        
        for (Contenido c : contenidos) {
            String titulo = c.getTitulo();
            if (titulo.length() > 28) {
                titulo = titulo.substring(0, 28) + "..";
            }
            System.out.printf("%-5d %-14s %-30s %-12s %-8s %-7s %-6d%n",
                    c.getId(), c.getTipo(), titulo,
                    c.getGenero(), c.getDuracion() + " min", c.getCalidad(), c.getAnioLanzamiento());
        }
        System.out.println("-".repeat(85));
        System.out.println("Total: " + contenidos.size() + " contenidos");
    }
    
    public void mostrarResultadosBusqueda(String genero, List<Contenido> resultados) {
        if (resultados.isEmpty()) {
            System.out.println("\nNo se encontro contenido del genero: " + genero);
            return;
        }
        
        System.out.println("\n-- Contenido del genero: " + genero + " --");
        for (Contenido c : resultados) {
            System.out.println("  - [" + c.getTipo() + "] " + c.getTitulo()
                    + " (" + c.getCalidad() + ", " + c.getAnioLanzamiento() + ")");
        }
    }
    
    public void mostrarDetalles(String detalles) {
        System.out.println("\n" + detalles);
    }
    
    public void mostrarReproduccion(String mensaje) {
        System.out.println("\n>> " + mensaje);
    }
    
    public void mostrarInfoContenido(Contenido c) {
        System.out.println("  Titulo: " + c.getTitulo() + " | Tipo: " + c.getTipo());
    }
    
    public void mostrarUsuario(Usuario u, Suscripcion sub) {
        System.out.println("\n-- INFORMACION DEL USUARIO --");
        System.out.println("ID:                " + u.getId());
        System.out.println("Nombre:            " + u.getNombre());
        System.out.println("Correo:            " + u.getCorreo());
        System.out.println("Fecha de registro: " + u.getFechaRegistro());
        if (sub != null) {
            System.out.println("Suscripcion:       " + sub.getTipoPlan() + " (" + sub.getCalidad() + ") - $" + String.format("%.2f", sub.getCostoMensual()));
        } else {
            System.out.println("Suscripcion:       Sin suscripcion activa");
        }
    }
    
    public void mostrarListaUsuarios(List<Usuario> usuarios) {
        if (usuarios.isEmpty()) {
            System.out.println("\nNo hay usuarios registrados.");
            return;
        }
        
        System.out.println("\n-- LISTA DE USUARIOS --");
        System.out.printf("%-5s %-25s %-30s %-15s%n", "ID", "Nombre", "Correo", "Registro");
        System.out.println("-".repeat(75));
        
        for (Usuario u : usuarios) {
            System.out.printf("%-5d %-25s %-30s %-15s%n",
                    u.getId(), u.getNombre(), u.getCorreo(), u.getFechaRegistro());
        }
    }
    
    public void mostrarSuscripcion(Usuario u, Suscripcion sub) {
        System.out.println("\n-- SUSCRIPCION ACTIVA DE " + u.getNombre().toUpperCase() + " --");
        System.out.println("Plan:            " + sub.getTipoPlan());
        System.out.println("Calidad:         " + sub.getCalidad());
        System.out.println("Costo mensual:   $" + String.format("%.2f", sub.getCostoMensual()));
        System.out.println("Fecha de inicio: " + sub.getFechaInicio());
        System.out.println("Estado:          Activa");
    }
    
    public void mostrarSuscripcionCreada(String tipoPlan, String calidad, double costo) {
        System.out.println("[OK] Suscripcion creada exitosamente!");
        System.out.println("  Plan: " + tipoPlan + " | Calidad: " + calidad);
        System.out.println("  Costo mensual: $" + String.format("%.2f", costo));
    }
    
    public void mostrarFavoritos(String nombreUsuario, List<Contenido> favoritos) {
        if (favoritos.isEmpty()) {
            System.out.println("El usuario no tiene contenido en favoritos.");
            return;
        }
        
        System.out.println("\n-- FAVORITOS DE " + nombreUsuario.toUpperCase() + " --");
        for (Contenido c : favoritos) {
            System.out.println("---------------------------------");
            System.out.println(c.obtenerDetalles()); // Polimorfismo (LSP)
        }
        System.out.println("---------------------------------");
    }
    
    public void mostrarRecomendaciones(String nombreUsuario, List<String> generos, List<Contenido> recomendaciones) {
        System.out.println("\n-- RECOMENDACIONES PARA " + nombreUsuario.toUpperCase() + " --");
        
        if (!generos.isEmpty()) {
            System.out.println("Generos preferidos: " + String.join(", ", generos));
            System.out.println();
        }
        
        if (recomendaciones.isEmpty()) {
            System.out.println("No hay recomendaciones disponibles.");
            System.out.println("Agregue contenido a favoritos para recibir recomendaciones.");
        } else {
            System.out.println("Te recomendamos:");
            for (Contenido c : recomendaciones) {
                System.out.println("  - [" + c.getTipo() + "] " + c.getTitulo()
                        + " - " + c.getGenero() + " (" + c.getCalidad() + ")");
            }
        }
    }
    
    // ======================== MENSAJES ========================
    
    public void mostrarBienvenida() {
        System.out.println("=== STREAMFLOW - SISTEMA DE GESTION DE CONTENIDO ===");
        System.out.println("Iniciando aplicacion...\n");
    }
    
    public void mostrarDespedida() {
        System.out.println("\nGracias por usar StreamFlow! Hasta pronto.");
    }
    
    public void mostrarExito(String mensaje) {
        System.out.println("[OK] " + mensaje);
    }
    
    public void mostrarError(String mensaje) {
        System.out.println("[ERROR] " + mensaje);
    }
    
    public void mostrarAdvertencia(String mensaje) {
        System.out.println("[!] " + mensaje);
    }
    
    public void mostrarInfo(String mensaje) {
        System.out.println("[INFO] " + mensaje);
    }
    
    public void mostrarErrorRegistroUsuario() {
        System.out.println("[ERROR] Error al registrar. Verifique:");
        System.out.println("  - Nombre (min. 2 caracteres)");
        System.out.println("  - Correo valido (con @ y .)");
        System.out.println("  - Correo no duplicado");
    }
    
    public void mostrarErrorSuscripcionActiva() {
        System.out.println("[ERROR] No se puede eliminar: el usuario tiene una suscripcion activa.");
        System.out.println("  Cancele la suscripcion primero.");
    }
    
    // ======================== UTILIDADES DE LECTURA ========================
    
    public int leerEntero(String mensaje) {
        System.out.print(mensaje);
        try {
            String linea = scanner.nextLine().trim();
            return Integer.parseInt(linea);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    public String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }
}
