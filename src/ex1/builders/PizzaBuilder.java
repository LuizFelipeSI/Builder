package ex1.builders;

import ex1.componentes.Borda;
import ex1.produtos.Pizza;

public class PizzaBuilder implements Builder {
    private String nome;
    private String tamanho;
    private Borda borda;

    @Override
    public void resetar() {
        this.nome = "";
        this.tamanho = "";
        this.borda = null;
    }

    @Override
    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    @Override
    public void setBorda(Borda borda) {
        this.borda = borda;
    }

    public Pizza getResultado() {
        return new Pizza(nome, tamanho, borda);
    }
}