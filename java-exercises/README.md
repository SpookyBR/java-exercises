# ☕ Java Practice

Exercícios e mini-projetos em Java feitos durante o curso de Ciência da Computação, organizados por tema: da orientação a objetos às estruturas de dados em árvore, passando por métodos numéricos e um motor de busca com consultas booleanas.

Tudo roda só com o JDK, sem frameworks nem dependências externas.

## 📚 Conteúdo

| # | Módulo | O que tem |
|---|--------|-----------|
| 01 | [Fundamentos de POO](01-poo-fundamentos) | Classes, objetos, encapsulamento, métodos e validações (conta bancária, aluno, retângulo...) |
| 02 | [Métodos numéricos](02-metodos-numericos) | Método da bisseção para encontrar raízes de funções |
| 03 | [Árvores binárias de busca](03-arvores-binarias) | Inserção, busca, remoção (recursiva e iterativa), percursos, altura, contagens |
| 04 | [Árvores B e B+](04-arvores-b) | Inserção com divisão de páginas, folhas encadeadas, impressão da estrutura |
| 05 | [Busca com árvore ternária](05-busca-arvore-ternaria) | Índice invertido + consultas `E`, `OU`, `NAO` e parênteses (Shunting Yard) |

## 🧠 Conceitos praticados

- **POO:** encapsulamento, construtores, validação de entrada
- **Estruturas de dados:** BST, árvore B, árvore B+, árvore ternária de busca
- **Algoritmos:** recursão e versões iterativas com pilha/fila, busca binária, bisseção, conversão infixa → pós-fixa
- **Java:** coleções (`List`, `Set`, `Deque`), classes internas, `Normalizer`, leitura de arquivos

## ▶️ Como executar

Requer **JDK 11 ou superior**.

```bash
# 1. compilar tudo (Linux / macOS / Git Bash)
javac -encoding UTF-8 -d out $(find . -name "*.java")
```

```powershell
# 1. compilar tudo (PowerShell)
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse -Filter *.java).FullName
```

```bash
# 2. executar o que quiser
java -cp out poo.DemoContaBancaria
java -cp out numerico.MetodoBissecao
java -cp out arvores.binaria.Main
java -cp out arvores.b.Main
java -cp out busca.SistemaBusca 05-busca-arvore-ternaria/documentos
```

Cada módulo tem seu próprio README com os detalhes e um exemplo de saída.

## 🗂️ Estrutura

```
java-practice/
├── 01-poo-fundamentos/          # package poo
├── 02-metodos-numericos/        # package numerico
├── 03-arvores-binarias/         # package arvores.binaria
├── 04-arvores-b/                # package arvores.b
└── 05-busca-arvore-ternaria/    # package busca (+ documentos de exemplo)
```

Cada módulo segue o mesmo padrão: `README.md` e `src/<pacote>/*.java`.

## 👤 Autor

**Miguel** — estudante de Ciência da Computação na Universidade Presbiteriana Mackenzie (São Paulo).
