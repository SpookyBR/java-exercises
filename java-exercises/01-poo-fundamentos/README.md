# 01 · Fundamentos de POO

Primeiros exercícios de orientação a objetos: modelar entidades do dia a dia como classes e usá-las em programas de demonstração.

## Classes

| Classe | Conceito praticado | Demo |
|--------|--------------------|------|
| `Pessoa` | atributos e método que devolve texto | `DemoPessoa` |
| `Produto` | atributos e resumo formatado | `DemoProduto` |
| `Retangulo` | **encapsulamento** (`private`), construtor, cálculo de área e perímetro | `DemoRetangulo` |
| `Aluno` | regra de negócio (aprovado com nota ≥ 7) | `DemoAluno` |
| `ContaBancaria` | depósito, saque e **validação** (valor inválido, saldo insuficiente) | `DemoContaBancaria` |
| `Livro` | modelo simples com disponibilidade | `DemoLivro` |

## Executar

A partir da raiz do repositório (depois de compilar, veja o [README principal](../README.md)):

```bash
java -cp out poo.DemoContaBancaria
```

```
Titular: João
Saldo atual: 1000.0
Após depósito de 500.0:
Saldo atual: 1500.0
Após saque de 200.0:
Saldo atual: 1300.0
Saldo insuficiente para saque.
```
