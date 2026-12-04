package arvores.binaria;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

/**
 * Árvore binária de busca (BST) de inteiros, sem valores repetidos.
 *
 * Reúne os exercícios de árvores da disciplina de Estruturas de Dados:
 * inserção, busca, remoção (recursiva e iterativa), contagens, altura,
 * percursos (recursivos e iterativos) e consultas auxiliares.
 *
 * Complexidade: as operações de busca, inserção e remoção custam O(h), onde h é a
 * altura da árvore (O(log n) se balanceada, O(n) no pior caso). Contagens e percursos
 * visitam todos os nós: O(n).
 */
public class ArvoreBinariaBusca {

    private No raiz;

    // ------------------------------------------------------------------
    // Inserção e busca
    // ------------------------------------------------------------------

    /** Insere o valor de forma recursiva. Valores repetidos são ignorados. */
    public void inserir(int valor) {
        raiz = inserir(raiz, valor);
    }

    private No inserir(No atual, int valor) {
        if (atual == null) {
            return new No(valor);
        }
        if (valor < atual.valor) {
            atual.esquerda = inserir(atual.esquerda, valor);
        } else if (valor > atual.valor) {
            atual.direita = inserir(atual.direita, valor);
        }
        return atual;
    }

    /** Busca recursiva. Retorna o nó que contém o valor, ou {@code null}. */
    public No buscar(int valor) {
        return buscar(raiz, valor);
    }

    private No buscar(No p, int valor) {
        if (p == null) return null;
        if (valor == p.valor) return p;
        if (valor < p.valor) return buscar(p.esquerda, valor);
        return buscar(p.direita, valor);
    }

    /**
     * Retorna o maior valor da árvore que seja menor ou igual a {@code n}
     * (o "piso" de n), ou {@code null} se todos os valores forem maiores que n.
     */
    public Integer buscarMaiorMenorOuIgual(int n) {
        No no = raiz;
        Integer melhorCandidato = null;

        while (no != null) {
            if (no.valor == n) {
                return no.valor;
            } else if (no.valor > n) {
                // passou do limite: procura valores menores à esquerda
                no = no.esquerda;
            } else {
                // valor válido: guarda como candidato e tenta achar um maior à direita
                melhorCandidato = no.valor;
                no = no.direita;
            }
        }
        return melhorCandidato;
    }

    /** Retorna o pai do nó {@code y}, ou {@code null} se y for a raiz ou não estiver na árvore. */
    public No buscarPai(No y) {
        if (this.raiz == null || y == null || this.raiz == y) {
            return null;
        }

        No atual = this.raiz;
        No pai = null;

        while (atual != null && atual != y) {
            pai = atual;

            if (y.valor < atual.valor) {
                atual = atual.esquerda;
            } else {
                atual = atual.direita;
            }
        }
        return (atual == y) ? pai : null;
    }

    // ------------------------------------------------------------------
    // Remoção
    // ------------------------------------------------------------------

    /** Remove o valor de forma recursiva. */
    public void remover(int valor) {
        raiz = remover(raiz, valor);
    }

    private No remover(No atual, int valor) {
        if (atual == null) return null;

        if (valor < atual.valor) {
            atual.esquerda = remover(atual.esquerda, valor);
        } else if (valor > atual.valor) {
            atual.direita = remover(atual.direita, valor);
        } else {
            // nó com um filho ou nenhum
            if (atual.esquerda == null) return atual.direita;
            else if (atual.direita == null) return atual.esquerda;

            // nó com dois filhos: substitui pelo sucessor (menor valor da subárvore direita)
            atual.valor = menorValor(atual.direita);
            atual.direita = remover(atual.direita, atual.valor);
        }
        return atual;
    }

    private int menorValor(No no) {
        int min = no.valor;
        while (no.esquerda != null) {
            min = no.esquerda.valor;
            no = no.esquerda;
        }
        return min;
    }

    /** Remove o valor sem recursão, controlando o pai do nó removido. */
    public void removerIterativo(int valor) {
        No atual = raiz;
        No pai = null;
        boolean filhoEsquerda = false;

        // busca o nó e seu pai
        while (atual != null && atual.valor != valor) {
            pai = atual;
            if (valor < atual.valor) {
                atual = atual.esquerda;
                filhoEsquerda = true;
            } else {
                atual = atual.direita;
                filhoEsquerda = false;
            }
        }

        if (atual == null) return; // valor não encontrado

        if (atual.esquerda == null && atual.direita == null) {
            // folha
            if (atual == raiz) raiz = null;
            else if (filhoEsquerda) pai.esquerda = null;
            else pai.direita = null;
        } else if (atual.esquerda == null) {
            // só filho à direita
            if (atual == raiz) raiz = atual.direita;
            else if (filhoEsquerda) pai.esquerda = atual.direita;
            else pai.direita = atual.direita;
        } else if (atual.direita == null) {
            // só filho à esquerda
            if (atual == raiz) raiz = atual.esquerda;
            else if (filhoEsquerda) pai.esquerda = atual.esquerda;
            else pai.direita = atual.esquerda;
        } else {
            // dois filhos: copia o sucessor e o desconecta da árvore
            No sucessorPai = atual;
            No sucessor = atual.direita;

            while (sucessor.esquerda != null) {
                sucessorPai = sucessor;
                sucessor = sucessor.esquerda;
            }

            atual.valor = sucessor.valor;

            if (sucessorPai != atual) {
                sucessorPai.esquerda = sucessor.direita;
            } else {
                sucessorPai.direita = sucessor.direita;
            }
        }
    }

    // ------------------------------------------------------------------
    // Contagens e altura
    // ------------------------------------------------------------------

    public int contarNos() {
        return contarNos(raiz);
    }

    private int contarNos(No p) {
        if (p == null) return 0;
        return 1 + contarNos(p.esquerda) + contarNos(p.direita);
    }

    public int contarFolhas() {
        return contarFolhas(raiz);
    }

    private int contarFolhas(No p) {
        if (p == null) return 0;
        if (p.esquerda == null && p.direita == null) return 1;
        return contarFolhas(p.esquerda) + contarFolhas(p.direita);
    }

    public int contarInternos() {
        return contarInternos(raiz);
    }

    private int contarInternos(No p) {
        if (p == null) return 0;
        if (p.esquerda == null && p.direita == null) return 0;
        return 1 + contarInternos(p.esquerda) + contarInternos(p.direita);
    }

    public int somaFolhas() {
        return somaFolhas(raiz);
    }

    private int somaFolhas(No p) {
        if (p == null) {
            return 0;
        }
        if (p.esquerda == null && p.direita == null) {
            return p.valor;
        }
        return somaFolhas(p.esquerda) + somaFolhas(p.direita);
    }

    /** Altura em número de nós do maior caminho da raiz até uma folha (árvore vazia = 0). */
    public int altura() {
        return altura(raiz);
    }

    private int altura(No p) {
        if (p == null) return 0;
        return 1 + Math.max(altura(p.esquerda), altura(p.direita));
    }

    // ------------------------------------------------------------------
    // Percursos
    // ------------------------------------------------------------------

    public List<Integer> preOrdem() {
        List<Integer> resultado = new ArrayList<>();
        preOrdem(raiz, resultado);
        return resultado;
    }

    private void preOrdem(No p, List<Integer> resultado) {
        if (p == null) return;
        resultado.add(p.valor);
        preOrdem(p.esquerda, resultado);
        preOrdem(p.direita, resultado);
    }

    /** Em ordem: devolve os valores em ordem crescente. */
    public List<Integer> emOrdem() {
        List<Integer> resultado = new ArrayList<>();
        emOrdem(raiz, resultado);
        return resultado;
    }

    private void emOrdem(No p, List<Integer> resultado) {
        if (p == null) return;
        emOrdem(p.esquerda, resultado);
        resultado.add(p.valor);
        emOrdem(p.direita, resultado);
    }

    public List<Integer> posOrdem() {
        List<Integer> resultado = new ArrayList<>();
        posOrdem(raiz, resultado);
        return resultado;
    }

    private void posOrdem(No p, List<Integer> resultado) {
        if (p == null) return;
        posOrdem(p.esquerda, resultado);
        posOrdem(p.direita, resultado);
        resultado.add(p.valor);
    }

    /** Pré-ordem sem recursão, usando uma pilha explícita. */
    public List<Integer> preOrdemIterativo() {
        List<Integer> resultado = new ArrayList<>();
        if (raiz == null) return resultado;

        Deque<No> pilha = new ArrayDeque<>();
        pilha.push(raiz);

        while (!pilha.isEmpty()) {
            No atual = pilha.pop();
            resultado.add(atual.valor);

            // a direita entra primeiro para que a esquerda seja processada antes
            if (atual.direita != null) pilha.push(atual.direita);
            if (atual.esquerda != null) pilha.push(atual.esquerda);
        }
        return resultado;
    }

    /** Percurso por nível (busca em largura), usando uma fila. */
    public List<Integer> percursoPorNivel() {
        List<Integer> resultado = new ArrayList<>();
        if (raiz == null) return resultado;

        Queue<No> fila = new ArrayDeque<>();
        fila.add(raiz);

        while (!fila.isEmpty()) {
            No atual = fila.poll();
            resultado.add(atual.valor);

            if (atual.esquerda != null) fila.add(atual.esquerda);
            if (atual.direita != null) fila.add(atual.direita);
        }
        return resultado;
    }

    // ------------------------------------------------------------------
    // Visualização
    // ------------------------------------------------------------------

    /**
     * Imprime a árvore "deitada": a raiz fica à esquerda, a subárvore direita em cima
     * e a esquerda embaixo. Cada nível de profundidade adiciona um recuo.
     */
    public void desenharDiagramaBarras() {
        desenhar(raiz, 0);
    }

    private void desenhar(No atual, int nivel) {
        if (atual == null) return;

        desenhar(atual.direita, nivel + 1);

        for (int i = 0; i < nivel; i++) {
            System.out.print("---- ");
        }
        System.out.println(atual.valor);

        desenhar(atual.esquerda, nivel + 1);
    }
}
