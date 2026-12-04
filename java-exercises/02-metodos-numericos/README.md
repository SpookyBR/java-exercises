# 02 · Métodos numéricos

## Método da bisseção

Encontra uma raiz de `f(x) = x³ − 9x + 3` dentro de um intervalo `[a, b]`.

**Ideia:** se `f(a)` e `f(b)` têm sinais opostos, existe uma raiz entre eles (Teorema de Bolzano). O algoritmo divide o intervalo ao meio, mantém a metade em que o sinal troca e repete até o intervalo ficar menor que a tolerância.

- Converge sempre, mas devagar: o erro cai pela metade a cada iteração.
- Para uma tolerância ε, são necessárias cerca de `log₂((b − a) / ε)` iterações.
- Se `f(a)` e `f(b)` tiverem o mesmo sinal, o método avisa e devolve `NaN`.

## Executar

```bash
java -cp out numerico.MetodoBissecao
```

```
Iniciando o método da Bisseção...
Erro calculado: 9.765625E-4
Raiz encontrada: 0.33740234375
```

Para testar outra função ou outro intervalo, altere `f(x)` e os valores iniciais em `main`.
