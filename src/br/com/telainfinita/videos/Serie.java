package br.com.telainfinita.videos;

public class Serie extends Base {
    private int episodioPortemporarada;
    private int temporada;

    public Serie(String titulo, String descricao, int anoDeLancamento, String genero,int episodioPorTemporada, int temporadas) {
        super(titulo, descricao, anoDeLancamento, genero);
    }
}
