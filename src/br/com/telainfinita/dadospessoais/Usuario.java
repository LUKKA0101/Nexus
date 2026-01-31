package br.com.telainfinita.dadospessoais;

public class Usuario {
    private String nome;
    private int idade;
    private String genero;
    private String plano;
    private boolean ativo;

    public Usuario(String nome, int idade, String genero, String plano, boolean ativo) {
        this.nome = nome;
        this.idade = idade;
        this.genero = genero;
        this.plano = plano;
        this.ativo = ativo;
    }

    public String getNome() {return nome;}
    public int getIdade() {return idade;}
    public String getGenero() {return genero;}
    public String getPlano() {return plano;}
    public boolean isAtivo() {return ativo;}
}
