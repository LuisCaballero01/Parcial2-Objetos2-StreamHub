package ar.edu.unahur.obj2.parcial2.catalogos.pistas;

import ar.edu.unahur.obj2.parcial2.catalogos.Podcast;

public class EpisodioPodcast extends Pista{
    private final Podcast podcast;

    public EpisodioPodcast(String titulo, Integer duracionSegundos, Podcast podcast){
        super(titulo, duracionSegundos);
        this.podcast = podcast;
    }

    @Override
    public Boolean esPremium() {
        return podcast.esPremium();
    }
}
