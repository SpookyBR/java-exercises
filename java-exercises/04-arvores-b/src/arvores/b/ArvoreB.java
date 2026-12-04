package arvores.b;

/**
 * Árvore B de inserção preventiva: páginas cheias são divididas (split) já na descida,
 * antes de inserir, de modo que a divisão nunca precise "voltar" para cima.
 *
 * Cada página guarda no máximo {@code d} chaves. Todas as folhas ficam no mesmo nível,
 * por isso a altura cresce apenas quando a raiz é dividida: O(log n).
 */
public class ArvoreB {
    Pagina raiz;
    int d;

    /** @param d ordem da árvore: número máximo de chaves por página */
    public ArvoreB(int d) {
        this.raiz = null;
        this.d = d;
    }

    public void inserir(int chave) {
        if (raiz == null) {
            raiz = new Pagina(d, true);
            raiz.s[0] = chave;
            raiz.n = 1;
            return;
        }

        if (raiz.n == d) {
            // raiz cheia: cria uma nova raiz e divide a antiga (a árvore cresce em altura)
            Pagina novaRaiz = new Pagina(d, false);
            novaRaiz.p[0] = raiz;

            dividirPagina(novaRaiz, 0, raiz);

            int i = 0;
            if (novaRaiz.s[0] < chave) {
                i = 1;
            }

            this.raiz = novaRaiz;
            inserirNaoCheia(this.raiz.p[i], chave);
        } else {
            inserirNaoCheia(raiz, chave);
        }
    }

    /** Insere em uma página que sabidamente não está cheia, dividindo filhos cheios na descida. */
    private void inserirNaoCheia(Pagina pag, int chave) {
        int i = pag.buscaBinariaPosicao(chave);

        if (pag.folha) {
            for (int j = pag.n - 1; j >= i; j--) {
                pag.s[j + 1] = pag.s[j];
            }
            pag.s[i] = chave;
            pag.n++;
        } else {
            if (pag.p[i].n == d) {
                dividirPagina(pag, i, pag.p[i]);

                if (pag.s[i] < chave) {
                    i++;
                }
            }

            inserirNaoCheia(pag.p[i], chave);
        }
    }

    /**
     * Divide uma página cheia em duas. A chave do meio sobe para a página pai.
     *
     * @param pai           página pai (não cheia)
     * @param indiceAbertura posição do filho cheio dentro do pai
     * @param paginaCheia   página que será dividida
     */
    private void dividirPagina(Pagina pai, int indiceAbertura, Pagina paginaCheia) {
        int meio = d / 2;

        // a nova página recebe a metade final das chaves
        Pagina novaPagina = new Pagina(d, paginaCheia.folha);
        novaPagina.n = d - 1 - meio;

        for (int j = 0; j < novaPagina.n; j++) {
            novaPagina.s[j] = paginaCheia.s[j + meio + 1];
        }

        // se não for folha, os ponteiros para filhos também são transferidos
        if (!paginaCheia.folha) {
            for (int j = 0; j <= novaPagina.n; j++) {
                novaPagina.p[j] = paginaCheia.p[j + meio + 1];
            }
        }

        paginaCheia.n = meio;

        // abre espaço no pai para o novo ponteiro...
        for (int j = pai.n; j >= indiceAbertura + 1; j--) {
            pai.p[j + 1] = pai.p[j];
        }
        pai.p[indiceAbertura + 1] = novaPagina;

        // ...e para a chave mediana que sobe
        for (int j = pai.n - 1; j >= indiceAbertura; j--) {
            pai.s[j + 1] = pai.s[j];
        }
        pai.s[indiceAbertura] = paginaCheia.s[meio];
        pai.n++;
    }

    /** Imprime a árvore página por página, com recuo proporcional ao nível. */
    public void imprimir() {
        imprimir(raiz, 0);
    }

    private void imprimir(Pagina pag, int nivel) {
        if (pag == null) return;

        StringBuilder linha = new StringBuilder("    ".repeat(nivel)).append("[");
        for (int i = 0; i < pag.n; i++) {
            if (i > 0) linha.append(" | ");
            linha.append(pag.s[i]);
        }
        System.out.println(linha.append("]"));

        if (!pag.folha) {
            for (int i = 0; i <= pag.n; i++) {
                imprimir(pag.p[i], nivel + 1);
            }
        }
    }
}
