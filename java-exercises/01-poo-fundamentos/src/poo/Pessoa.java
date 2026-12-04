package poo;

/** Pessoa com nome e idade, capaz de se apresentar em texto. */
public class Pessoa {
    String nome;
    int idade;

    public String apresentar(String nome, int idade) {
        return "Olá, meu nome é " + nome + " e tenho " + idade + " anos.";
    }
}
