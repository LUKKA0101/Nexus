import br.com.telainfinita.dadospessoais.Usuario;
import br.com.telainfinita.videos.Filme;
import br.com.telainfinita.videos.Serie;

import java.util.ArrayList;

public class Main  {
    public static void main(String[] args) {
        ArrayList<Filme> filmes = getFilmes();
        System.out.println("\n");
        System.out.println("Filmes:");
        System.out.println("Filmes: " + filmes.getFirst().getTitulo());


        //-----------------------------------

        ArrayList<Serie> series = getSerie();
        System.out.println("\n");
        System.out.println("Series:");
        System.out.println("Serie: " + series.get(0).getTitulo());

        //-----------------------------------

        ArrayList<Usuario> usuario = getPessoas();
        System.out.println("\n");
        System.out.println("Usuario:");
        System.out.println("Pessoas: " + usuario.getFirst().getNome());;
    }

    //Series Array

    private static ArrayList<Serie> getSerie() {
        ArrayList<Serie> series = new ArrayList<>();
        series.add(new Serie("GOT", "guerra antiga", 2000, "Ação", 20, 10));
        return series;
    }


    private static ArrayList<Filme> getFilmes() {
        ArrayList<Filme> filmes = new ArrayList<>();
        filmes.add(new Filme("It a coisa🤡", "bla bla", 2015, "Terror", 180));
        filmes.add( new Filme("It a coisa 2", "Esse palhaço de novo", 2018, "Terror", 130));

        return filmes;
    }

    private static  ArrayList<Usuario> getPessoas() {
        ArrayList<Usuario> pessoas = new ArrayList<>();

        pessoas.add(new Usuario("Lucas", 20, "Homem", "Plus", true));
        return pessoas;
    }
}