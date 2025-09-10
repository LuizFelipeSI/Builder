package ex2.produtos;

import ex2.componentes.Arma;
import ex2.componentes.Armadura;

public class Ficha {
    private final String classe;
    private final String nome;
    private final Arma arma;
    private final Armadura armadura;

    public Ficha(String classe, String nome, Arma arma, Armadura armadura) {
        this.classe = classe;
        this.nome = nome;
        this.arma = arma;
        this.armadura = armadura;
    }

    public String imprimir() {
        String info = "";
        info += "Classe: " + classe + "\n";
        info += "Nome: " + nome + "\n";
        info += "Arma: " + arma.getArma() + "\n";
        info += "Armadura: " + armadura.getArmadura() + "\n";

        return info;
    }
}