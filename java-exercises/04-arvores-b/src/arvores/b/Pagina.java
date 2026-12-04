package arvores.b;

/**
 * Página (nó) de uma árvore B.
 *
 * Notação usada nos slides da disciplina:
 * <ul>
 *   <li>{@code s[]} - chaves armazenadas, em ordem crescente</li>
 *   <li>{@code p[]} - ponteiros para as páginas filhas (d + 1 posições)</li>
 *   <li>{@code n}   - quantidade de chaves em uso</li>
 *   <li>{@code d}   - ordem da árvore (máximo de chaves por página)</li>
 * </ul>
 */
class Pagina {
    int[] s;
    Pagina[] p;
    int n;
    boolean folha;
    int d;

    public Pagina(int d, boolean folha) {
        this.d = d;
        this.folha = folha;
        this.s = new int[d];
        this.p = new Pagina[d + 1];
        this.n = 0;
    }

    /**
     * Busca binária dentro da página.
     *
     * @return o índice da chave, se ela existir; senão, a posição onde ela deveria ser inserida
     */
    public int buscaBinariaPosicao(int chaveAlvo) {
        int inicio = 0;
        int fim = this.n - 1;

        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;
            if (this.s[meio] == chaveAlvo) {
                return meio;
            } else if (this.s[meio] < chaveAlvo) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }
        return inicio;
    }
}
