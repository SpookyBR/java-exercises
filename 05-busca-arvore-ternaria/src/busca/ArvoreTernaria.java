package busca;

import java.util.ArrayList;
import java.util.List;

/**
 * Árvore ternária de busca que associa cada palavra aos arquivos em que ela aparece
 * (um índice invertido).
 *
 * Inserir e buscar uma palavra de tamanho L custa O(L + log N) em média, onde N é o
 * número de nós da árvore.
 */
public class ArvoreTernaria {
    private NoTernario raiz;

    public void inserir(String palavra, String arquivo) {
        if (palavra == null || palavra.isEmpty()) return;
        raiz = inserir(raiz, palavra.toCharArray(), 0, arquivo);
    }

    private NoTernario inserir(NoTernario no, char[] palavra, int pos, String arquivo) {
        char c = palavra[pos];

        if (no == null) {
            no = new NoTernario(c);
        }

        if (c < no.caractere) {
            no.esquerda = inserir(no.esquerda, palavra, pos, arquivo);
        } else if (c > no.caractere) {
            no.direita = inserir(no.direita, palavra, pos, arquivo);
        } else if (pos < palavra.length - 1) {
            no.meio = inserir(no.meio, palavra, pos + 1, arquivo);
        } else {
            no.fimDaPalavra = true;
            // evita registrar o mesmo arquivo duas vezes para uma palavra
            if (!no.arquivosAssociados.contains(arquivo)) {
                no.arquivosAssociados.add(arquivo);
            }
        }
        return no;
    }

    /** Retorna os arquivos associados à palavra, ou uma lista vazia se ela não existir. */
    public List<String> buscar(String palavra) {
        if (palavra == null || palavra.isEmpty()) return new ArrayList<>();
        NoTernario no = buscar(raiz, palavra.toCharArray(), 0);
        if (no != null && no.fimDaPalavra) {
            return no.arquivosAssociados;
        }
        return new ArrayList<>();
    }

    private NoTernario buscar(NoTernario no, char[] palavra, int pos) {
        if (no == null) return null;
        char c = palavra[pos];

        if (c < no.caractere) {
            return buscar(no.esquerda, palavra, pos);
        } else if (c > no.caractere) {
            return buscar(no.direita, palavra, pos);
        } else if (pos < palavra.length - 1) {
            return buscar(no.meio, palavra, pos + 1);
        } else {
            return no;
        }
    }
}
