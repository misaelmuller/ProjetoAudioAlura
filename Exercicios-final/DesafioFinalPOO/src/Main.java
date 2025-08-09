import br.com.desafio.calculos.Calcula;

import br.com.desafio.modelos.Musicas;
import br.com.desafio.modelos.Podcasts;

public class Main {
    public static void main(String[] args) {
        Musicas musica1 = new Musicas();
        musica1.setCriador("a");
        musica1.setAlbum("b");
        musica1.setGenero("c");
        musica1.setNumeroDaFaixa(1);
        musica1.setNomeDaFaixa("d");
        musica1.setDuracaoEmSegundos(62);
        musica1.setOuvintes(1000);
        musica1.setParceria("e");
        musica1.setCurtidas(1000);
//testesss
        musica1.musica();
        Calcula calcula=new Calcula();
        calcula.classifica(musica1);
        System.out.println("-----------------");

        Podcasts podcasts=new Podcasts();
        podcasts.setCriador("POO");
        podcasts.setNumeroDeEpisodio(1);
        podcasts.setNomeDeEpisodio("java");
        podcasts.setDia(9);
        podcasts.setMes(8);
        podcasts.setAno(2025);
        podcasts.setDuracaoEmSegundos(5400);
        podcasts.setOuvintes(100);
        podcasts.setCurtidas(10);
        podcasts.setGenero("conversa");

        podcasts.podcast();

        calcula.classifica(podcasts);
    }
}