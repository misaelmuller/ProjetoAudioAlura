package br.com.desafio.modelos;

public class Audio {
    private int duracaoEmSegundos;
    private int duracaoEmMinutos=0;
    private int duracaoEmHoras=0;
    private int ouvintes;
    private String criador;
    private String genero;
    private int curtidas;

    public int getCurtidas() {
        return curtidas;
    }

    public void setCurtidas(int curtidas) {
        this.curtidas = curtidas;
    }

    @Override
    public String toString() {
        return super.toString();
    }

    public int getDuracaoEmSegundos() {
        return duracaoEmSegundos;
    }

    public int getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }

    public int getDuracaoEmHoras() {
        return duracaoEmHoras;
    }

    public void setDuracaoEmSegundos(int duracaoEmSegundos) {
        if(duracaoEmSegundos >= 60){ //1 minuto ou mais
            int resS=duracaoEmSegundos%60;//pega a sobra dos segundos
            duracaoEmSegundos-=resS;//deixa só os minutos
            this.duracaoEmMinutos=duracaoEmSegundos/60;//converte para minutos
            this.duracaoEmSegundos=resS;//volta os segundos de sobra
            if(duracaoEmMinutos >=60){//1 hora ou mais
                this.duracaoEmHoras=duracaoEmMinutos/60;
            }
        }else{//menos de 1 minuto
            this.duracaoEmSegundos=duracaoEmSegundos;
        }
    }

    public int getOuvintes() {
        return ouvintes;
    }

    public void setOuvintes(int ouvintes) {
        this.ouvintes = ouvintes;
    }

    public String getCriador() {
        return criador;
    }

    public void setCriador(String criador) {
        this.criador = criador;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }



}