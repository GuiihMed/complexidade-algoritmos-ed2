# Complexidade de Algoritmos (Notação Big-O)

Trabalho de Estruturas de Dados 2 — Unipê, Prof. Edkallenn (Ed).
Aluno: Guilherme Medeiros

Link do vídeo no YouTube: https://youtu.be/gOXgMGjJ9iI

## Sobre o assunto

A ideia deste trabalho é mostrar na prática por que algoritmos diferentes têm desempenhos tão distantes quando a quantidade de dados cresce. Em vez de medir apenas o tempo no relógio (que varia de um computador para outro), a notação Big-O analisa quantos passos o código executa no pior caso conforme o tamanho da entrada (`n`) aumenta.

Para demonstrar isso em Java, separei cada complexidade em uma classe:

- `AcessoConstante.java` — `O(1)` (acesso direto pelo índice do vetor)
- `BuscaBinaria.java` — `O(log n)` (divide o vetor ordenado pela metade a cada passo)
- `BuscaLinear.java` — `O(n)` (percorre o vetor item por item; usada também para mostrar melhor, médio e pior caso)
- `VerificarDuplicados.java` — `O(n²)` (dois laços `for` comparando todos os pares)
- `Main.java` — roda os testes de casos e compara o tempo e o número de operações para `n = 1.000`, `10.000` e `50.000`

## Como compilar e executar

Com o Java (JDK) instalado, abra o terminal na pasta dos arquivos e rode:

```bash
javac *.java
java Main
```
