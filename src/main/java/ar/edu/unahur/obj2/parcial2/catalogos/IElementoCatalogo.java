package ar.edu.unahur.obj2.parcial2.catalogos;

import java.util.List;

import ar.edu.unahur.obj2.parcial2.catalogos.pistas.Pista;

public interface IElementoCatalogo{
    String getTitulo();
    Integer getId();
    Integer getDuracionTotalSegundos();
    List<Pista> getPistas();
    Integer getCantidadPistas();
}
