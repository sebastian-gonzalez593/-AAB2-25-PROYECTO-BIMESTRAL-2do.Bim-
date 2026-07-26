package Modelo;

public class Pelicula extends Contenido {
    private String director;
    private String actorPrincipal;
    
    public Pelicula(String titulo, String genero, int duracion, String calidad,
                    String descripcion, int anioLanzamiento,
                    String director, String actorPrincipal) {
        super(titulo, genero, duracion, calidad, descripcion, anioLanzamiento);
        this.director = director;
        this.actorPrincipal = actorPrincipal;
    }
    
    @Override
    public String reproducir() {
        return "Reproduciendo película: " + titulo + " dirigida por " + director + " en calidad " + calidad;
    }
    
    @Override
    public String obtenerDetalles() {
        return "Película: " + titulo + "\n"
             + "Director: " + director + "\n"
             + "Actor principal: " + actorPrincipal + "\n"
             + "Género: " + genero + "\n"
             + "Duración: " + duracion + " min\n"
             + "Calidad: " + calidad + "\n"
             + "Año: " + anioLanzamiento + "\n"
             + "Descripción: " + descripcion;
    }
    
    @Override
    protected String definirTipo() {
        return "Pelicula";
    }
    
    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getActorPrincipal() {
        return actorPrincipal;
    }

    public void setActorPrincipal(String actorPrincipal) {
        this.actorPrincipal = actorPrincipal;
    }
}
