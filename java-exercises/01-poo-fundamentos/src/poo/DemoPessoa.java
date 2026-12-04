package poo;

public class DemoPessoa {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa();
        System.out.println(pessoa1.apresentar("João", 25));

        Pessoa pessoa2 = new Pessoa();
        System.out.println(pessoa2.apresentar("Maria", 30));
    }
}
