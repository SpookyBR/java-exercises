# 03 · Árvores binárias de busca

Uma única classe, `ArvoreBinariaBusca`, reúne os exercícios de árvores binárias da disciplina de Estruturas de Dados. Os valores ficam ordenados: tudo à esquerda de um nó é menor, tudo à direita é maior.

## Operações

| Grupo | Métodos | Custo |
|-------|---------|-------|
| Inserção e busca | `inserir`, `buscar`, `buscarMaiorMenorOuIgual`, `buscarPai` | O(h) |
| Remoção | `remover` (recursiva), `removerIterativo` | O(h) |
| Contagens | `contarNos`, `contarFolhas`, `contarInternos`, `somaFolhas`, `altura` | O(n) |
| Percursos | `preOrdem`, `emOrdem`, `posOrdem`, `preOrdemIterativo`, `percursoPorNivel` | O(n) |
| Visualização | `desenharDiagramaBarras` | O(n) |

`h` é a altura da árvore: O(log n) se ela estiver balanceada e O(n) no pior caso.

## Destaques

- **Remoção com dois filhos:** o nó é substituído pelo *sucessor* (menor valor da subárvore direita), nas duas versões, recursiva e iterativa.
- **`buscarMaiorMenorOuIgual(n)`:** devolve o maior valor da árvore que seja ≤ `n` (o "piso"), em uma única descida, sem visitar a árvore toda.
- **Pré-ordem iterativa** com pilha explícita e **percurso por nível** com fila.

## Exercícios → implementação

| Exercício | Onde está |
|-----------|-----------|
| Contar total de nós | `contarNos()` |
| Contar folhas | `contarFolhas()` |
| Contar nós internos | `contarInternos()` |
| Percursos pré/em/pós-ordem e pré-ordem iterativo | `preOrdem()`, `emOrdem()`, `posOrdem()`, `preOrdemIterativo()` |
| Percurso por nível | `percursoPorNivel()` |
| Busca e inserção recursivas | `buscar()`, `inserir()` |
| Altura da árvore | `altura()` |
| Remoção recursiva e iterativa | `remover()`, `removerIterativo()` |
| Diagrama de barras | `desenharDiagramaBarras()` |
| Maior valor menor ou igual a n | `buscarMaiorMenorOuIgual()` |
| Pai de um nó | `buscarPai()` |
| Soma das folhas | `somaFolhas()` |

## Executar

```bash
java -cp out arvores.binaria.Main
```

```
=== Consultas ===
Total de nós:      8
Total de folhas:   4
Nós internos:      4
Soma das folhas:   26
Altura:            4
Pré-ordem:         [8, 3, 1, 6, 4, 7, 10, 14]
Em ordem:          [1, 3, 4, 6, 7, 8, 10, 14]
Por nível:         [8, 3, 10, 1, 6, 14, 4, 7]
...

=== Remoção ===
Árvore original:
---- ---- 80
---- 70
---- ---- 60
50
---- ---- 40
---- 30
---- ---- 20
```

O diagrama de barras mostra a árvore "deitada": a raiz fica à esquerda, a subárvore direita em cima e a esquerda embaixo.
