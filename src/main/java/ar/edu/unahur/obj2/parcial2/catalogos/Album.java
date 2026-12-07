package ar.edu.unahur.obj2.parcial2.catalogos;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unahur.obj2.parcial2.catalogos.pistas.Cancion;
import ar.edu.unahur.obj2.parcial2.catalogos.pistas.Pista;

public class Album implements IElementoCatalogo{
    private final Integer id;
    private final String titulo;
    private final String artista;
    private List<Cancion> canciones = new ArrayList<Cancion>();

    public Album(Integer id, String titulo, String artista, List<Cancion> canciones){
        this.id = id;
        this.titulo = titulo;
        this.artista = artista;
        this.canciones = canciones;
    }

// Propio
    public String getArtista(){
        return this.artista;
    }

    @Override
    public String getTitulo(){
        return this.titulo;
    }

    @Override
    public Integer getId(){
        return this.id;
    }

    @Override
    public Integer getDuracionTotalSegundos(){
        return canciones.stream().mapToInt(c -> c.getDuracionTotalSegundos()).sum();
    }

    @Override
    public List<Pista> getPistas(){
        return List.copyOf(canciones);
    }

    @Override
    public Integer cantidadPistas(){
        return canciones.size();
    }
}
