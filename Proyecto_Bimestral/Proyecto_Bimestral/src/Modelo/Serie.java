package Modelo;

public class Serie extends Contenido {
    private int temporadas;
    private int capitulos;
    private boolean enEmision;
    
    public Serie(String titulo, String genero, int duracion, String calidad,
                 String descripcion, int anioLanzamiento,
                 int temporadas, int capitulos, boolean enEmision) {
        super(titulo, genero, duracion, calidad, descripcion, anioLanzamiento);
        this.temporadas = temporadas;
        this.capitulos = capitulos;
        this.enEmision = enEmision;
    }
    
    @Override
    public String reproducir() {
        String estado = enEmision ? "(En emisión)" : "(Finalizada)";
        return "Reproduciendo serie: " + titulo + " - " + temporadas + " temporadas " + estado + " en calidad " + calidad;
    }
    
    @Override
    public String obtenerDetalles() {
        return "Serie: " + titulo + "\n"
             + "Temporadas: " + temporadas + "\n"
             + "Capítulos: " + capitulos + "\n"
             + "En emisión: " + (enEmision ? "Sí" : "No") + "\n"
             + "Género: " + genero + "\n"
             + "Duración por capítulo: " + duracion + " min\n"
             + "Calidad: " + calidad + "\n"
             + "Año: " + anioLanzamiento + "\n"
             + "Descripción: " + descripcion;
    }
    
    @Override
    protected String definirTipo() {
        return "Serie";
    }
    
    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public int getCapitulos() {
        return capitulos;
    }

    public void setCapitulos(int capitulos) {
        this.capitulos = capitulos;
    }

    public boolean isEnEmision() {
        return enEmision;
    }

    public void setEnEmision(boolean enEmision) {
        this.enEmision = enEmision;
    }
}
