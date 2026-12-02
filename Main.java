public class Main {

    // monta um vetor ordenado de 0 ate tam - 1 para os testes
    public static int[] gerarVetor(int tam) {
        int[] v = new int[tam];
        for (int i = 0; i < tam; i++) {
            v[i] = i;
        }
        return v;
    }

    public static void main(String[] args) {
        // Parte 1: melhor, medio e pior caso na busca linear
        System.out.println("Teste de casos (vetor com 10.000 elementos)");
        int[] vetorTeste = gerarVetor(10000);

        System.out.println("\nMelhor caso (numero 0, logo no inicio):");
        BuscaLinear.buscar(vetorTeste, 0);

        System.out.println("\nCaso medio (numero 5000, no meio):");
        BuscaLinear.buscar(vetorTeste, 5000);

        System.out.println("\nPior caso (numero -1, nao existe no vetor):");
        BuscaLinear.buscar(vetorTeste, -1);

        // Parte 2: comparacao de tempo conforme o tamanho do vetor aumenta
        System.out.println("\nComparacao de tempo no pior caso");
        int[] tamanhos = {1000, 10000, 50000};

        for (int i = 0; i < tamanhos.length; i++) {
            int n = tamanhos[i];
            int[] v = gerarVetor(n);

            System.out.println("\nTamanho n = " + n);

            long ini = System.nanoTime();
            AcessoConstante.pegarElemento(v, n / 2);
            long fim = System.nanoTime();
            System.out.printf("O(1) acesso direto: %.4f ms\n", (fim - ini) / 1000000.0);

            ini = System.nanoTime();
            BuscaBinaria.buscar(v, -1);
            fim = System.nanoTime();
            System.out.printf("O(log n) tempo: %.4f ms\n", (fim - ini) / 1000000.0);

            ini = System.nanoTime();
            BuscaLinear.buscar(v, -1);
            fim = System.nanoTime();
            System.out.printf("O(n) tempo: %.4f ms\n", (fim - ini) / 1000000.0);

            ini = System.nanoTime();
            VerificarDuplicados.temRepetido(v);
            fim = System.nanoTime();
            System.out.printf("O(n^2) tempo: %.4f ms\n", (fim - ini) / 1000000.0);
        }
    }
}
