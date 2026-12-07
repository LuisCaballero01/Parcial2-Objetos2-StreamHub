package ar.edu.unahur.obj2.parcial2.catalogos;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unahur.obj2.parcial2.catalogos.pistas.EpisodioPodcast;
import ar.edu.unahur.obj2.parcial2.catalogos.pistas.Pista;

public class Podcast implements IElementoCatalogo{
    private final Integer id;
    private final String titulo;
    private final Boolean esPremium;
    private List<EpisodioPodcast> episodios = new ArrayList<EpisodioPodcast>();

    public Podcast(Integer id, String titulo, Boolean esPremium){
        this.id = id;
        this.titulo = titulo;
        this.esPremium = esPremium;
    }

// Propio
    public Boolean esPremium(){
        return this.esPremium;
    }

// Implementación
    @Override
    public String getTitulo() {
        return this.titulo;
    }

    @Override
    public Integer getId() {
        return this.id;
    }

    @Override
    public Integer getDuracionTotalSegundos() {
        return episodios.stream().mapToInt(e -> e.getDuracionTotalSegundos()).sum();
    }

    @Override
    public List<Pista> getPistas(){
        return List.copyOf(episodios);
    }

    @Override
    public Integer getCantidadPistas() {
        return episodios.size();
    }

}
