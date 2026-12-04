package poo;

/** Produto de loja com preço e quantidade em estoque. */
public class Produto {
    String nome;
    double preco;
    int quantidadeEmEstoque;

    public String exibirResumo(String nome, double preco, int quantidadeEmEstoque) {
        return "Produto: " + nome + ", Preço: R$" + preco + ", Quantidade em estoque: " + quantidadeEmEstoque;
    }
}
