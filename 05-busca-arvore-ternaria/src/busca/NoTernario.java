package busca;

import java.util.ArrayList;
import java.util.List;

/**
 * Nó de uma árvore ternária de busca (TST).
 *
 * Cada nó guarda um caractere e três ligações: {@code esquerda} (caracteres menores),
 * {@code direita} (maiores) e {@code meio} (próximo caractere da mesma palavra).
 * Quando o nó marca o fim de uma palavra, {@code arquivosAssociados} lista os documentos
 * em que ela aparece.
 */
public class NoTernario {
    public char caractere;
    public NoTernario esquerda, meio, direita;
    public boolean fimDaPalavra;
    public List<String> arquivosAssociados;

    public NoTernario(char caractere) {
        this.caractere = caractere;
        this.fimDaPalavra = false;
        this.arquivosAssociados = new ArrayList<>();
    }
}
