package ex2.builders;

import ex2.componentes.Arma;
import ex2.componentes.Armadura;
import ex2.produtos.Ficha;

public class FichaBuilder implements Builder {
    private String classe;
    private String nome;
    private Arma arma;
    private Armadura armadura;

    @Override
    public void resetar() {
        this.classe = "";
        this.nome = "";
        this.arma = null;
        this.armadura = null;
    }

    @Override
    public void setClasse(String classe) {
        this.classe = classe;
    }

    @Override
    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public void setArma(Arma arma) {
        this.arma = arma;
    }

    @Override
    public void setArmadura(Armadura armadura) {
        this.armadura = armadura;
    }


    public Ficha getResultado() {
        return new Ficha(classe, nome, arma, armadura);
    }
}
