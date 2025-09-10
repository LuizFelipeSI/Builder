package ex2;

import ex2.builders.FichaBuilder;
import ex2.builders.PersonagemBuilder;
import ex2.diretor.Diretor;
import ex2.produtos.Ficha;
import ex2.produtos.Personagem;

public class App {
    public static void main(String[] args) throws Exception {
        Diretor diretor = new Diretor();

        PersonagemBuilder builder = new PersonagemBuilder();
        diretor.constructArqueiro(builder);

        Personagem personagem = builder.getResultado();
        System.out.println("Personagem criado: " + personagem.getNome());

        FichaBuilder fichaBuilder = new FichaBuilder();
        diretor.constructArqueiro(fichaBuilder);
        
        Ficha fichaPersonagem = fichaBuilder.getResultado();
        System.out.println("\nFicha do personagem\n" + fichaPersonagem.imprimir());
    }
}
