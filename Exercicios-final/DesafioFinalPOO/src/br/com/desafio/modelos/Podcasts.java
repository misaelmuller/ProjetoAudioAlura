package br.com.desafio.modelos;

import br.com.desafio.calculos.Popularidade;

public class Podcasts extends Audio implements Popularidade {
    private String nomeDeEpisodio;
    private int numeroDeEpisodio;
    private int dia;
    private int mes;
    private int ano;

    public String getNomeDeEpisodio() {
        return nomeDeEpisodio;
    }

    public void setNomeDeEpisodio(String nomeDeEpisodio) {
        this.nomeDeEpisodio = nomeDeEpisodio;
    }

    public int getNumeroDeEpisodio() {
        return numeroDeEpisodio;
    }

    public void setNumeroDeEpisodio(int numeroDeEpisodio) {
        this.numeroDeEpisodio = numeroDeEpisodio;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    @Override
    public int popular() {
        return getOuvintes()/getCurtidas();
    }

    public void podcast(){
        System.out.println("""
                Criadores: %s
                Episodio: %d - %s
                data de postagem: %02d/%02d/%02d
                Duração: %02d:%02d:%02d
                Ouvintes: %d
                Genero: %S
                Curtidas %d
                """.formatted(getCriador(),getNumeroDeEpisodio(),
                getNomeDeEpisodio(),getDia(),getMes(),getAno(),getDuracaoEmHoras(),getDuracaoEmMinutos(),
                getDuracaoEmSegundos(),getOuvintes(),getGenero(),getCurtidas()));

    }

}
