package ar.edu.unahur.obj2.parcial2.catalogos;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unahur.obj2.parcial2.catalogos.pistas.Cancion;
import ar.edu.unahur.obj2.parcial2.catalogos.pistas.Pista;
import ar.edu.unahur.obj2.parcial2.excepciones.ArtistaIncompatibleException;

public class Album implements IElementoCatalogo{
    private final Integer id;
    private final String titulo;
    private final String artista;
    private List<Cancion> canciones = new ArrayList<Cancion>();

    public Album(Integer id, String titulo, String artista){
        this.id = id;
        this.titulo = titulo;
        this.artista = artista;
    }

// Propio
    public String getArtista(){
        return this.artista;
    }

    public void agregarCancion(Cancion unaCancion){
        if (!unaCancion.getArtista().equals(this.artista)){
            throw new ArtistaIncompatibleException();
        }
        canciones.add(unaCancion);
    }

// Implementación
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
    public Integer getCantidadPistas(){
        return canciones.size();
    }
}
