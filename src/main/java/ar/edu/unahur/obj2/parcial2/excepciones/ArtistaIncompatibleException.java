package ar.edu.unahur.obj2.parcial2.excepciones;

public class ArtistaIncompatibleException extends StreamHubException{

    public ArtistaIncompatibleException() {
        super("La canción que se intenta añadir, es de un artista distinto al del álbum.");
    }

}
