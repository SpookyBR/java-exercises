package arvores.b;

/** Insere as mesmas chaves em uma árvore B e em uma árvore B+ para comparar as estruturas. */
public class Main {

    public static void main(String[] args) {
        int[] chaves = {10, 20, 5, 6, 12, 30, 7, 17, 3, 25, 40, 1, 15, 22, 35};

        ArvoreB arvoreB = new ArvoreB(4);
        ArvoreBMais arvoreBMais = new ArvoreBMais(4);
        for (int chave : chaves) {
            arvoreB.inserir(chave);
            arvoreBMais.inserir(chave);
        }

        System.out.println("=== Árvore B (ordem 4) ===");
        arvoreB.imprimir();

        System.out.println();
        System.out.println("=== Árvore B+ (ordem 4) ===");
        arvoreBMais.imprimir();
    }
}
