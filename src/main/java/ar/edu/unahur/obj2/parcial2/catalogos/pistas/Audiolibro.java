package ar.edu.unahur.obj2.parcial2.catalogos.pistas;

import java.util.List;

import ar.edu.unahur.obj2.parcial2.catalogos.IElementoCatalogo;

public class Audiolibro extends Pista implements IElementoCatalogo{
    private final Integer id;
    private final String autor;

    public Audiolibro(String titulo, Integer duracionSegundos, Integer id, String autor){
        super(titulo, duracionSegundos);
        this.id = id;
        this.autor = autor;
    }

// Propio
    public String getAutor(){
        return this.autor;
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
    public Boolean esPremium() {
        return Boolean.TRUE;
    }

}
