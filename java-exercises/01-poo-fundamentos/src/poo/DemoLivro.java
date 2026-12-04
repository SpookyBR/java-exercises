package poo;

public class DemoLivro {
    public static void main(String[] args) {
        Livro livro = new Livro();
        livro.titulo = "Estruturas de Dados em Java";
        livro.autor = "Autor de exemplo";
        livro.disponivel = true;

        System.out.println(livro.titulo + " (" + livro.autor + ") - "
                + (livro.disponivel ? "disponível" : "emprestado"));
    }
}
