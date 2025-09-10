package ex1.builders;

import ex1.componentes.Borda;
import ex1.produtos.Comanda;

public class ComandaBuilder implements Builder {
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

    public Comanda getResultado() {
        return new Comanda(nome, tamanho, borda);
    }
}
