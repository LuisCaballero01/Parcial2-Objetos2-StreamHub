package ar.edu.unahur.obj2.parcial2.excepciones;

/**
 * PlaylistCiclicaException
 */
public class PlaylistCiclicaException extends StreamHubException{

    public PlaylistCiclicaException() {
        super("Está intentando añadir esta misma playlist dentro de sí misma (Directamente, o por medio de otra playlist que la contiene).");
    }

}
