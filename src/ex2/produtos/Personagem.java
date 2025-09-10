package ex2.produtos;

import ex2.componentes.Arma;
import ex2.componentes.Armadura;

public class Personagem {
    private final String classe;
    private final String nome;
    private final Arma arma;
    private final Armadura armadura;

    public Personagem(String classe, String nome, Arma arma, Armadura armadura) {
        this.classe = classe;
        this.nome = nome;
        this.arma = arma;
        this.armadura = armadura;
    }

    public String getClasse() {
        return classe;
    }

    public String getNome() {
        return nome;
    }

    public Arma getArma() {
        return arma;
    }

    public Armadura getArmadura() {
        return armadura;
    }
}