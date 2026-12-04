package arvores.binaria;

/** Demonstração das operações de {@link ArvoreBinariaBusca}. */
public class Main {

    public static void main(String[] args) {
        demonstrarConsultas();
        System.out.println();
        demonstrarRemocao();
        System.out.println();
        demonstrarPiso();
    }

    /** Contagens, altura, busca e percursos numa árvore de exemplo. */
    private static void demonstrarConsultas() {
        /*
                  8
                /   \
               3     10
              / \      \
             1   6      14
                / \
               4   7
        */
        ArvoreBinariaBusca arvore = new ArvoreBinariaBusca();
        for (int v : new int[] {8, 3, 10, 1, 6, 14, 4, 7}) {
            arvore.inserir(v);
        }

        System.out.println("=== Consultas ===");
        System.out.println("Total de nós:      " + arvore.contarNos());
        System.out.println("Total de folhas:   " + arvore.contarFolhas());
        System.out.println("Nós internos:      " + arvore.contarInternos());
        System.out.println("Soma das folhas:   " + arvore.somaFolhas());
        System.out.println("Altura:            " + arvore.altura());

        System.out.println("Pré-ordem:         " + arvore.preOrdem());
        System.out.println("Pré-ordem (iter.): " + arvore.preOrdemIterativo());
        System.out.println("Em ordem:          " + arvore.emOrdem());
        System.out.println("Pós-ordem:         " + arvore.posOrdem());
        System.out.println("Por nível:         " + arvore.percursoPorNivel());

        No no6 = arvore.buscar(6);
        System.out.println("Buscar 6:          " + (no6 != null ? "encontrado" : "não encontrado"));
        System.out.println("Pai do 6:          " + arvore.buscarPai(no6).getValor());

        arvore.inserir(5);
        System.out.println("Após inserir 5 -> por nível: " + arvore.percursoPorNivel()
                + ", altura: " + arvore.altura());
    }

    /** Remoção recursiva e iterativa, acompanhadas pelo diagrama de barras. */
    private static void demonstrarRemocao() {
        ArvoreBinariaBusca arvore = new ArvoreBinariaBusca();
        for (int v : new int[] {50, 30, 70, 20, 40, 60, 80}) {
            arvore.inserir(v);
        }

        System.out.println("=== Remoção ===");
        System.out.println("Árvore original:");
        arvore.desenharDiagramaBarras();

        System.out.println("\nRemovendo o 20 (recursivo):");
        arvore.remover(20);
        arvore.desenharDiagramaBarras();

        System.out.println("\nRemovendo o 30 (iterativo):");
        arvore.removerIterativo(30);
        arvore.desenharDiagramaBarras();
    }

    /** Maior valor menor ou igual a n. */
    private static void demonstrarPiso() {
        /*
                 10
                /  \
               5    15
              / \   / \
             2   7 12  20
        */
        ArvoreBinariaBusca arvore = new ArvoreBinariaBusca();
        for (int v : new int[] {10, 5, 15, 2, 7, 12, 20}) {
            arvore.inserir(v);
        }

        System.out.println("=== Maior valor menor ou igual a n ===");
        for (int n : new int[] {13, 7, 1, 25}) {
            System.out.println("n = " + n + " -> " + arvore.buscarMaiorMenorOuIgual(n));
        }
    }
}
