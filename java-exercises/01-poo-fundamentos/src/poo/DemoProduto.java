package poo;

public class DemoProduto {
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        System.out.println(produto1.exibirResumo("Notebook", 300.00, 10));

        Produto produto2 = new Produto();
        System.out.println(produto2.exibirResumo("Smartphone", 1500.00, 5));

        Produto produto3 = new Produto();
        System.out.println(produto3.exibirResumo("Fone de ouvido", 200.00, 20));
    }
}
