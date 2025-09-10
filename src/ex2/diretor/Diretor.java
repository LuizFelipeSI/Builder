package ex2.diretor;

import ex2.builders.Builder;
import ex2.componentes.Arma;
import ex2.componentes.Armadura;

public class Diretor {

    public void constructArqueiro(Builder builder) {
        builder.resetar();
        builder.setClasse("Arqueiro");
        builder.setNome("Legolas");
        builder.setArma(new Arma("arco"));
        builder.setArmadura(new Armadura("sem armadura"));
    }

    public void constructGuerreiro(Builder builder) {
        builder.resetar();
        builder.setClasse("Guerreiro");
        builder.setNome("Geralt");
        builder.setArma(new Arma());
        builder.setArmadura(new Armadura());
    }
}
