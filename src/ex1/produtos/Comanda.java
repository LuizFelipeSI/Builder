package ex1.produtos;

import ex1.componentes.Borda;

public class Comanda {
    private final String nome;
    private final String tamanho;
    private final Borda borda;

    public Comanda(String nome, String tamanho, Borda borda) {
        this.nome = nome;
        this.tamanho = tamanho;
        this.borda = borda;
    }

    public String imprimir() {
        String info = "";
        info += "Pizza: " + nome + "\n";
        info += "Tamanho: " + tamanho + "\n";
        info += "Tipo de borda: " + borda.getBorda() + "\n";

        return info;
    }
}