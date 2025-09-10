package ex2.builders;

import ex2.componentes.Arma;
import ex2.componentes.Armadura;

public interface Builder {
    void resetar();
    void setClasse(String classe);
    void setNome(String nome);
    void setArma(Arma arma);
    void setArmadura(Armadura armadura);
}