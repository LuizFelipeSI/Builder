package ex1.diretor;

import ex1.builders.Builder;
import ex1.componentes.Borda;

public class Diretor {

    public void constructCalabresa(Builder builder) {
        builder.resetar();
        builder.setNome("calabresa");
        builder.setTamanho("grande");
        builder.setBorda(new Borda("com recheio"));
    }

    public void constructMarguerita(Builder builder) {
        builder.resetar();
        builder.setNome("marguerita");
        builder.setTamanho("pequena");
        builder.setBorda(new Borda());
    }
}
