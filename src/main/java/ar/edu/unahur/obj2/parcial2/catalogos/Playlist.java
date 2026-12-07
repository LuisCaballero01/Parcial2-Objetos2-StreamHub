package ar.edu.unahur.obj2.parcial2.catalogos;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unahur.obj2.parcial2.catalogos.pistas.Pista;
import ar.edu.unahur.obj2.parcial2.excepciones.PlaylistCiclicaException;

public class Playlist implements IElementoCatalogo{
    private final Integer id;
    private final String titulo;
    private List<IElementoCatalogo> contenidos = new ArrayList<IElementoCatalogo>();

    public Playlist(Integer id, String titulo){
        this.id = id;
        this.titulo = titulo;
    }

// Propio TODO revisar en los tests, es un poco embolante
    public void agregarContenido(IElementoCatalogo unElemento){
        if (esUnaPlaylist(unElemento) && contieneEstaMismaPlaylist((Playlist)unElemento)){
            throw new PlaylistCiclicaException();
        }
        contenidos.add(unElemento);
    }

    private Boolean esUnaPlaylist(IElementoCatalogo unElemento){
        return unElemento instanceof Playlist;
    }

    private Boolean estaLaPlaylistEntreLosContenidos(Playlist unaPlaylist){
        return contenidos.stream().anyMatch(e -> esUnaPlaylist(e) && ((Playlist) e).contieneEstaMismaPlaylist(unaPlaylist));
    }

    private Boolean contieneEstaMismaPlaylist(Playlist unaPlaylist){
        return esEstaMismaPlaylist(unaPlaylist) || estaLaPlaylistEntreLosContenidos(unaPlaylist);
    }

    private Boolean esEstaMismaPlaylist(Playlist unaPlaylist){
        return unaPlaylist.equals(this);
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
        return contenidos.stream().mapToInt(e -> e.getDuracionTotalSegundos()).sum();
    }

    @Override
    public List<Pista> getPistas(){
        return contenidos.stream().flatMap(e -> e.getPistas().stream()).toList();
    }

    @Override
    public Integer getCantidadPistas(){
        return contenidos.stream().mapToInt(e -> e.getCantidadPistas()).sum();
    }

}
