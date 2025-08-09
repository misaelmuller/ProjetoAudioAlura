package br.com.desafio.calculos;

public class Calcula {
    //fazer segundos em horas e minutos
    public void classifica(Popularidade popularidade){
        if(popularidade.popular() <=5){
            System.out.println("muito popular");
        } else if (popularidade.popular()>=6) {
            System.out.println("talvez goste");

        }
    }
}
