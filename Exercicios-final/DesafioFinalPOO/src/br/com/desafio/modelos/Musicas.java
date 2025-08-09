package br.com.desafio.modelos;

import br.com.desafio.calculos.Popularidade;

public class Musicas extends Audio implements Popularidade {
    private String nomeDaFaixa;
    private int numeroDaFaixa;
    private String parceria;
    private String album;
    private int contadorDeParceria=0;

    public String getNomeDaFaixa() {
        return nomeDaFaixa;
    }

    public void setNomeDaFaixa(String nomeDaFaixa) {
        this.nomeDaFaixa = nomeDaFaixa;
    }

    public int getNumeroDaFaixa() {
        return numeroDaFaixa;
    }

    public void setNumeroDaFaixa(int numeroDaFaixa) {
        this.numeroDaFaixa = numeroDaFaixa;
    }

    public String getParceria() {
        return parceria;
    }

    public void setParceria(String parceria) {
        if(parceria.equals("")) {

        }else if(contadorDeParceria==0){
            this.parceria = parceria;
            contadorDeParceria++;
        }else{
            this.parceria=(this.parceria+(", ")+parceria);
            contadorDeParceria++;
        }
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String mostraCriadorEParceria(){
        if(parceria==null){
            return "Artista: "+getCriador();
        }else{
            return "Artista: "+getCriador()+" FT. "+parceria;
        }
    }

    public void musica(){
        System.out.println(mostraCriadorEParceria());
        System.out.println("""
                Album: %S
                Faixa: %02d - %s
                Duração: %02d:%02d
                Ouvintes: %d
                Genero: %S
                Curtidas %d
                """.formatted(album,getNumeroDaFaixa(),getNomeDaFaixa(),getDuracaoEmMinutos(),getDuracaoEmSegundos(),getOuvintes(),getGenero(),getCurtidas()));

    }

    @Override
    public int popular() {
        return getOuvintes()/getCurtidas();
    }
}