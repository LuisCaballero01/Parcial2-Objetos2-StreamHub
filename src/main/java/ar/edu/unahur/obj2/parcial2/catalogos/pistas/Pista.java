package ar.edu.unahur.obj2.parcial2.catalogos.pistas;

public abstract class Pista{
    protected final String titulo;
    protected final Integer duracionTotalSegundos;

    public Pista(String titulo, Integer duracionSegundos){
        this.titulo = titulo;
        this.duracionTotalSegundos = duracionSegundos;
    }

// Hecho así para que cuando sea extendido por las pistas que son elementos del catálogo, ya cumplan con la interfaz.
    public String getTitulo(){
        return this.titulo;
    }
    public Integer getDuracionTotalSegundos(){
        return this.duracionTotalSegundos;
    }
//

    public abstract Boolean esPremium();
    
}
