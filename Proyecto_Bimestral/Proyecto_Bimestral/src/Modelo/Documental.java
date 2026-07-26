package Modelo;

public class Documental extends Contenido {
    private String tema;
    private String narrador;
    
    public Documental(String titulo, String genero, int duracion, String calidad,
                      String descripcion, int anioLanzamiento,
                      String tema, String narrador) {
        super(titulo, genero, duracion, calidad, descripcion, anioLanzamiento);
        this.tema = tema;
        this.narrador = narrador;
    }
    
    @Override
    public String reproducir() {
        return "Reproduciendo documental: " + titulo + " narrado por " + narrador + " en calidad " + calidad;
    }
    
    @Override
    public String obtenerDetalles() {
        return "Documental: " + titulo + "\n"
             + "Tema: " + tema + "\n"
             + "Narrador: " + narrador + "\n"
             + "Género: " + genero + "\n"
             + "Duración: " + duracion + " min\n"
             + "Calidad: " + calidad + "\n"
             + "Año: " + anioLanzamiento + "\n"
             + "Descripción: " + descripcion;
    }
    
    @Override
    protected String definirTipo() {
        return "Documental";
    }
    
    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public String getNarrador() {
        return narrador;
    }

    public void setNarrador(String narrador) {
        this.narrador = narrador;
    }
}
