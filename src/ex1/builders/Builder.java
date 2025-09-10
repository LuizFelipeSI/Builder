package ex1.builders;

import ex1.componentes.Borda;

public interface Builder {
    void resetar();
    void setNome(String nome);
    void setTamanho(String tamanho);
    void setBorda(Borda borda);
}