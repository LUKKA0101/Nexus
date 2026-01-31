package br.com.telainfinita.videos;

public class Base {
    private final String titulo;
    private final String descricao;
    private final int anoDeLancamento;
    private final String genero;

    public Base (String titulo, String descricao, int anoDeLancamento, String genero) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.anoDeLancamento = anoDeLancamento;
        this.genero = genero;
    }

    public String getTitulo() {return titulo;}
    public String getDescricao() {return descricao;}
    public int getAnoDeLancamento() {return anoDeLancamento;}
    public String getGenero() {return genero;}
}
