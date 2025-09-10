package ex1;

import ex1.builders.PizzaBuilder;
import ex1.builders.ComandaBuilder;
import ex1.diretor.Diretor;
import ex1.produtos.Pizza;
import ex1.produtos.Comanda;

public class App {
    public static void main(String[] args) throws Exception {
        Diretor diretor = new Diretor();

        PizzaBuilder builder = new PizzaBuilder();
        diretor.constructCalabresa(builder);

        Pizza pizza = builder.getResultado();
        System.out.println("Pizza feita: sabor " + pizza.getNome());

        ComandaBuilder comandaBuilder = new ComandaBuilder();
        diretor.constructCalabresa(comandaBuilder);
        
        Comanda comandaPizza = comandaBuilder.getResultado();
        System.out.println("\nPedido feito\n" + comandaPizza.imprimir());
    }
}
