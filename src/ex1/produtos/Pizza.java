package ex1.produtos;

import ex1.componentes.Borda;

public class Pizza {
    private final String nome;
    private final String tamanho;
    private final Borda borda;

    public Pizza(String nome, String tamanho, Borda borda) {
        this.nome = nome;
        this.tamanho = tamanho;
        this.borda = borda;
    }

    public String getNome() {
        return nome;
    }

    public String getTamanho() {
        return tamanho;
    }

    public Borda getBorda() {
        return borda;
    }
}