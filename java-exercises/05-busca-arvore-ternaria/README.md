# 05 · Motor de busca com árvore ternária

Mini-projeto: um buscador de documentos de texto que aceita **consultas booleanas**.

## Como funciona

1. **Indexação:** cada palavra dos arquivos `.txt` é normalizada (sem acentos, sem pontuação, minúscula) e inserida em uma **árvore ternária de busca**. No nó final de cada palavra fica a lista de arquivos em que ela aparece (índice invertido).
2. **Consulta:** a expressão digitada é convertida de infixa para pós-fixa com o algoritmo **Shunting Yard**.
3. **Avaliação:** a expressão pós-fixa é resolvida com uma pilha de conjuntos de documentos: `E` é interseção, `OU` é união e `NAO` é o complemento em relação a todos os documentos.

Precedência: `NAO` > `E` > `OU`. Parênteses são aceitos. Os operadores devem ser escritos em **maiúsculas**.

## Estrutura

| Classe | Papel |
|--------|-------|
| `NoTernario` | caractere + filhos esquerda / meio / direita + arquivos associados |
| `ArvoreTernaria` | inserção e busca de palavras |
| `SistemaBusca` | indexação da pasta, interpretação e avaliação das consultas, interface de terminal |

## Executar

A partir da raiz do repositório (depois de compilar, veja o [README principal](../README.md)):

```bash
java -cp out busca.SistemaBusca 05-busca-arvore-ternaria/documentos
```

Se nenhuma pasta for informada, o programa procura uma pasta chamada `documentos` no diretório atual.

```
> multa E contrato
Arquivos encontrados:
processo01.txt
processo02.txt
processo04.txt

> casa OU terreno
Arquivos encontrados:
processo01.txt
processo02.txt
processo03.txt

> NAO (casa OU terreno)
Arquivos encontrados:
processo04.txt

> inexistente
Nenhum arquivo encontrado.
```

Digite `sair` para encerrar.
