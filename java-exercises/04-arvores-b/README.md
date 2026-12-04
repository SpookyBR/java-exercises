# 04 · Árvores B e B+

Duas estruturas pensadas para armazenamento em disco e bancos de dados: cada nó guarda **várias chaves**, o que deixa a árvore larga e baixa e reduz o número de acessos a disco.

| | `ArvoreB` | `ArvoreBMais` |
|---|-----------|---------------|
| Onde ficam as chaves | em todas as páginas | só nas **folhas** (os nós internos guardam cópias-guia) |
| Folhas | independentes | **encadeadas** em lista, ótimo para varrer intervalos |
| Divisão (split) | preventiva, já na descida | ao estourar o limite, propagando para cima |
| Parâmetro | `d`: máximo de chaves por página | `ordem`: máximo de filhos por nó |

Em ambas a inserção custa O(log n), porque todas as folhas ficam sempre no mesmo nível: a árvore só cresce em altura quando a raiz é dividida.

## Executar

```bash
java -cp out arvores.b.Main
```

Mesmas 15 chaves inseridas nas duas árvores, ordem 4:

```
=== Árvore B (ordem 4) ===
[6 | 10 | 20 | 30]
    [1 | 3 | 5]
    [7]
    [12 | 15 | 17]
    [22 | 25]
    [35 | 40]

=== Árvore B+ (ordem 4) ===
[20]
    [6, 10, 15]
        [1, 3, 5]
        [6, 7]
        [10, 12]
        [15, 17]
    [30]
        [20, 22, 25]
        [30, 35, 40]
Folhas encadeadas: [1, 3, 5] -> [6, 7] -> [10, 12] -> [15, 17] -> [20, 22, 25] -> [30, 35, 40]
```

Repare que na B+ todas as chaves aparecem nas folhas e que percorrer a lista encadeada dá as chaves em ordem crescente, sem subir nem descer na árvore.

## Notação

A classe `Pagina` usa a notação dos slides da disciplina: `s[]` (chaves), `p[]` (ponteiros para filhos), `n` (chaves em uso) e `d` (ordem).
