package br.com.alura.screen.calculos;

import br.com.alura.screen.modelos.Filme;
import br.com.alura.screen.modelos.Serie;
import br.com.alura.screen.modelos.Titulo;

public class CalculadoraDeTempo {
    private int tempoTotal = 0;

    public int getTempoTotal() {
        return tempoTotal;
    }


    public void inclui(Titulo titulo){
        System.out.println("Adicionando duracao em minutos de " + titulo);
        this.tempoTotal += titulo.getDuracaoEmMinutos();

    }



}
