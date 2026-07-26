package Controlador;

import Modelo.*;
import Entidad.*;
import Servicio.SuscripcionService;
import Vista.VistaConsola;
import java.util.List;

/**
 * Controlador principal que coordina la lógica entre la Vista y los demás controladores.
 * SRP: Solo maneja flujo de control y lógica de coordinación, NO imprime ni lee datos.
 */
public class ControladorVista {
    private final VistaConsola vista;
    private final ControladorContenido controladorContenido;
    private final ControladorUsuario controladorUsuario;
    private final ControladorSuscripcion controladorSuscripcion;

    public ControladorVista() {
        this.vista = new VistaConsola();
        this.controladorContenido = new ControladorContenido();
        this.controladorUsuario = new ControladorUsuario();
        this.controladorSuscripcion = new ControladorSuscripcion();
    }

    public void iniciar() {
        vista.mostrarBienvenida();
        
        int opcion;
        do {
            opcion = vista.mostrarMenuPrincipal();
            
            switch (opcion) {
                case 1 -> menuContenido();
                case 2 -> menuUsuarios();
                case 3 -> menuSuscripciones();
                case 4 -> menuFavoritos();
                case 0 -> vista.mostrarDespedida();
                default -> vista.mostrarAdvertencia("Opcion no valida. Intente de nuevo.");
            }
        } while (opcion != 0);
    }

    // ======================== FLUJO CONTENIDO ========================

    private void menuContenido() {
        int opcion;
        do {
            opcion = vista.mostrarMenuContenido();
            
            switch (opcion) {
                case 1 -> agregarContenido();
                case 2 -> listarContenido();
                case 3 -> buscarPorGenero();
                case 4 -> verDetallesContenido();
                case 5 -> reproducirContenido();
                case 6 -> eliminarContenido();
                case 0 -> {}
                default -> vista.mostrarAdvertencia("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private void agregarContenido() {
        int tipo = vista.pedirTipoContenido();
        if (tipo < 1 || tipo > 3) {
            vista.mostrarAdvertencia("Tipo no valido.");
            return;
        }
        
        // Recoger datos comunes desde la Vista
        String titulo = vista.pedirTitulo();
        String genero = vista.pedirGenero();
        int duracion = vista.pedirDuracion();
        String calidad = vista.pedirCalidad();
        String descripcion = vista.pedirDescripcion();
        int anio = vista.pedirAnio();
        
        // Crear el objeto según tipo (Polimorfismo)
        Contenido contenido = null;
        
        switch (tipo) {
            case 1 -> {
                String director = vista.pedirDirector();
                String actor = vista.pedirActorPrincipal();
                contenido = new Pelicula(titulo, genero, duracion, calidad, descripcion, anio, director, actor);
            }
            case 2 -> {
                int temporadas = vista.pedirTemporadas();
                int capitulos = vista.pedirCapitulos();
                boolean enEmision = vista.pedirEnEmision();
                contenido = new Serie(titulo, genero, duracion, calidad, descripcion, anio, temporadas, capitulos, enEmision);
            }
            case 3 -> {
                String tema = vista.pedirTema();
                String narrador = vista.pedirNarrador();
                contenido = new Documental(titulo, genero, duracion, calidad, descripcion, anio, tema, narrador);
            }
        }
        
        // Delegar al controlador de contenido
        if (contenido != null && controladorContenido.agregarContenido(contenido)) {
            vista.mostrarExito("Contenido agregado exitosamente.");
        } else {
            vista.mostrarError("Error al agregar contenido. Verifique los datos.");
        }
    }

    private void listarContenido() {
        List<Contenido> contenidos = controladorContenido.obtenerTodos();
        vista.mostrarListaContenido(contenidos);
    }

    private void buscarPorGenero() {
        String genero = vista.pedirGenero();
        List<Contenido> resultados = controladorContenido.buscarPorGenero(genero);
        vista.mostrarResultadosBusqueda(genero, resultados);
    }

    private void verDetallesContenido() {
        int id = vista.pedirId("contenido");
        String detalles = controladorContenido.obtenerDetallesContenido(id);
        vista.mostrarDetalles(detalles);
    }

    private void reproducirContenido() {
        int id = vista.pedirId("contenido a reproducir");
        // Polimorfismo: cada subtipo ejecuta su propia version de reproducir()
        String mensaje = controladorContenido.reproducirContenido(id);
        vista.mostrarReproduccion(mensaje);
    }

    private void eliminarContenido() {
        int id = vista.pedirId("contenido a eliminar");
        
        Contenido c = controladorContenido.obtenerContenido(id);
        if (c == null) {
            vista.mostrarError("No se encontro contenido con ID: " + id);
            return;
        }
        
        vista.mostrarInfoContenido(c);
        
        if (vista.confirmar("Eliminar \"" + c.getTitulo() + "\" (" + c.getTipo() + ")?")) {
            if (controladorContenido.eliminarContenido(id)) {
                vista.mostrarExito("Contenido eliminado exitosamente.");
            } else {
                vista.mostrarError("Error al eliminar el contenido.");
            }
        } else {
            vista.mostrarInfo("Operacion cancelada.");
        }
    }

    // ======================== FLUJO USUARIOS ========================

    private void menuUsuarios() {
        int opcion;
        do {
            opcion = vista.mostrarMenuUsuarios();
            
            switch (opcion) {
                case 1 -> registrarUsuario();
                case 2 -> consultarUsuario();
                case 3 -> listarUsuarios();
                case 4 -> eliminarUsuario();
                case 0 -> {}
                default -> vista.mostrarAdvertencia("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private void registrarUsuario() {
        String nombre = vista.pedirNombre();
        String correo = vista.pedirCorreoParaRegistro();
        
        if (controladorUsuario.registrarUsuario(nombre, correo)) {
            vista.mostrarExito("Usuario registrado exitosamente.");
        } else {
            vista.mostrarErrorRegistroUsuario();
        }
    }

    private void consultarUsuario() {
        String correo = vista.pedirCorreo();
        Usuario u = controladorUsuario.obtenerUsuarioPorCorreo(correo);
        
        if (u == null) {
            vista.mostrarError("No se encontro usuario con ese correo.");
            return;
        }
        
        Suscripcion sub = controladorSuscripcion.obtenerSuscripcionActiva(u.getId());
        vista.mostrarUsuario(u, sub);
    }

    private void listarUsuarios() {
        List<Usuario> usuarios = controladorUsuario.obtenerTodos();
        vista.mostrarListaUsuarios(usuarios);
    }

    private void eliminarUsuario() {
        String correo = vista.pedirCorreo();
        Usuario u = controladorUsuario.obtenerUsuarioPorCorreo(correo);
        
        if (u == null) {
            vista.mostrarError("No se encontro usuario con ese correo.");
            return;
        }
        
        if (controladorUsuario.tienesSuscripcionActiva(u.getId())) {
            vista.mostrarErrorSuscripcionActiva();
            return;
        }
        
        if (vista.confirmar("Eliminar al usuario \"" + u.getNombre() + "\"?")) {
            if (controladorUsuario.eliminarUsuario(u.getId())) {
                vista.mostrarExito("Usuario eliminado exitosamente.");
            } else {
                vista.mostrarError("Error al eliminar el usuario.");
            }
        } else {
            vista.mostrarInfo("Operacion cancelada.");
        }
    }

    // ======================== FLUJO SUSCRIPCIONES ========================

    private void menuSuscripciones() {
        int opcion;
        do {
            opcion = vista.mostrarMenuSuscripciones();
            
            switch (opcion) {
                case 1 -> nuevaSuscripcion();
                case 2 -> verSuscripcion();
                case 3 -> cancelarSuscripcion();
                case 0 -> {}
                default -> vista.mostrarAdvertencia("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private void nuevaSuscripcion() {
        String correo = vista.pedirCorreo();
        Usuario u = controladorUsuario.obtenerUsuarioPorCorreo(correo);
        
        if (u == null) {
            vista.mostrarError("No se encontro usuario con ese correo.");
            return;
        }
        
        // Mostrar planes con precios calculados
        double costoBasico = controladorSuscripcion.calcularCosto("Basico");
        double costoEstandar = controladorSuscripcion.calcularCosto("Estandar");
        double costoPremium = controladorSuscripcion.calcularCosto("Premium");
        
        int planOpcion = vista.pedirPlan(costoBasico, costoEstandar, costoPremium);
        
        String tipoPlan = switch (planOpcion) {
            case 1 -> "Basico";
            case 2 -> "Estandar";
            case 3 -> "Premium";
            default -> null;
        };
        
        if (tipoPlan == null) {
            vista.mostrarAdvertencia("Plan no valido.");
            return;
        }
        
        // Delegar al controlador de suscripcion
        int resultado = controladorSuscripcion.suscribir(u.getId(), tipoPlan);
        
        switch (resultado) {
            case SuscripcionService.EXITO -> {
                String calidad = controladorSuscripcion.obtenerCalidadPorPlan(tipoPlan);
                double costo = controladorSuscripcion.calcularCosto(tipoPlan);
                vista.mostrarSuscripcionCreada(tipoPlan, calidad, costo);
            }
            case SuscripcionService.ERROR_YA_TIENE_SUSCRIPCION ->
                vista.mostrarError("El usuario ya tiene una suscripcion activa.");
            case SuscripcionService.ERROR_USUARIO_NO_EXISTE ->
                vista.mostrarError("El usuario no existe.");
            default ->
                vista.mostrarError("Error al crear la suscripcion.");
        }
    }

    private void verSuscripcion() {
        String correo = vista.pedirCorreo();
        Usuario u = controladorUsuario.obtenerUsuarioPorCorreo(correo);
        
        if (u == null) {
            vista.mostrarError("No se encontro usuario con ese correo.");
            return;
        }
        
        Suscripcion sub = controladorSuscripcion.obtenerSuscripcionActiva(u.getId());
        
        if (sub != null) {
            vista.mostrarSuscripcion(u, sub);
        } else {
            vista.mostrarInfo("El usuario no tiene suscripcion activa.");
        }
    }

    private void cancelarSuscripcion() {
        String correo = vista.pedirCorreo();
        Usuario u = controladorUsuario.obtenerUsuarioPorCorreo(correo);
        
        if (u == null) {
            vista.mostrarError("No se encontro usuario con ese correo.");
            return;
        }
        
        Suscripcion sub = controladorSuscripcion.obtenerSuscripcionActiva(u.getId());
        if (sub == null) {
            vista.mostrarInfo("El usuario no tiene suscripcion activa.");
            return;
        }
        
        if (vista.confirmar("Cancelar suscripcion " + sub.getTipoPlan() + " de " + u.getNombre() + "?")) {
            if (controladorSuscripcion.cancelarSuscripcion(u.getId())) {
                vista.mostrarExito("Suscripcion cancelada exitosamente.");
            } else {
                vista.mostrarError("Error al cancelar la suscripcion.");
            }
        } else {
            vista.mostrarInfo("Operacion cancelada.");
        }
    }

    // ======================== FLUJO FAVORITOS ========================

    private void menuFavoritos() {
        int opcion;
        do {
            opcion = vista.mostrarMenuFavoritos();
            
            switch (opcion) {
                case 1 -> agregarFavorito();
                case 2 -> verFavoritos();
                case 3 -> eliminarFavorito();
                case 4 -> verRecomendaciones();
                case 0 -> {}
                default -> vista.mostrarAdvertencia("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private void agregarFavorito() {
        String correo = vista.pedirCorreo();
        Usuario u = controladorUsuario.obtenerUsuarioPorCorreo(correo);
        
        if (u == null) {
            vista.mostrarError("Usuario no encontrado.");
            return;
        }
        
        int contenidoId = vista.pedirId("contenido");
        
        if (controladorSuscripcion.agregarFavorito(u.getId(), contenidoId)) {
            vista.mostrarExito("Contenido agregado a favoritos.");
        } else {
            vista.mostrarError("Contenido no existe o ya esta en favoritos.");
        }
    }

    private void verFavoritos() {
        String correo = vista.pedirCorreo();
        Usuario u = controladorUsuario.obtenerUsuarioPorCorreo(correo);
        
        if (u == null) {
            vista.mostrarError("Usuario no encontrado.");
            return;
        }
        
        List<Contenido> favoritos = controladorSuscripcion.obtenerFavoritos(u.getId());
        vista.mostrarFavoritos(u.getNombre(), favoritos);
    }

    private void eliminarFavorito() {
        String correo = vista.pedirCorreo();
        Usuario u = controladorUsuario.obtenerUsuarioPorCorreo(correo);
        
        if (u == null) {
            vista.mostrarError("Usuario no encontrado.");
            return;
        }
        
        int contenidoId = vista.pedirId("contenido a quitar de favoritos");
        
        if (controladorSuscripcion.eliminarFavorito(u.getId(), contenidoId)) {
            vista.mostrarExito("Contenido eliminado de favoritos.");
        } else {
            vista.mostrarError("El contenido no esta en favoritos.");
        }
    }

    private void verRecomendaciones() {
        String correo = vista.pedirCorreo();
        Usuario u = controladorUsuario.obtenerUsuarioPorCorreo(correo);
        
        if (u == null) {
            vista.mostrarError("Usuario no encontrado.");
            return;
        }
        
        List<String> generos = controladorSuscripcion.obtenerGenerosPreferidos(u.getId());
        List<Contenido> recomendaciones = controladorSuscripcion.obtenerRecomendaciones(u.getId());
        vista.mostrarRecomendaciones(u.getNombre(), generos, recomendaciones);
    }
}
