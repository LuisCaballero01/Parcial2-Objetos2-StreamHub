package ar.edu.unahur.obj2.parcial2.catalogos.pistas;

import java.util.List;

import ar.edu.unahur.obj2.parcial2.catalogos.IElementoCatalogo;

public class Cancion extends Pista implements IElementoCatalogo{
    private final Integer id;
    private final String artista;
    private final String genero;
    private final Boolean esPremium;
    private Integer cantReproducciones = 0;

    public Cancion(String titulo, Integer duracionSegundos, Integer id, String artista, String genero, Boolean esPremium){
        super(titulo, duracionSegundos);
        this.id = id;
        this.artista = artista;
        this.genero = genero;
        this.esPremium = esPremium;
    }

// Propio
    public String getArtista(){
        return this.artista;
    }

    public String getGenero(){
        return this.genero;
    }

    public Integer getCantReproducciones(){
        return this.cantReproducciones;
    }

    public void reproducir(){
        cantReproducciones += 1;
    }

    public void descontarReproduccion(){
        cantReproducciones -= 1;
    }

// Implementación
    @Override
    public Integer getId() {
        return this.id;
    }

    @Override
    public List<Pista> getPistas() {
        return List.of(this);
    }

    @Override
    public Integer getCantidadPistas() {
        return 1;
    }

// Herencia
    @Override
    public Boolean esPremium(){
        return this.esPremium;
    }
}
