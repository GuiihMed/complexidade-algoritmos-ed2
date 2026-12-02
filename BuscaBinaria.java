public class BuscaBinaria {

    // O(log n): precisa de vetor ordenado e divide o intervalo ao meio
    public static int buscar(int[] v, int x) {
        int ini = 0;
        int fim = v.length - 1;
        int passos = 0;

        while (ini <= fim) {
            passos++;
            int meio = (ini + fim) / 2;

            if (v[meio] == x) {
                System.out.println("Busca binaria: achou em " + passos + " passos");
                return meio;
            } else if (v[meio] < x) {
                ini = meio + 1; // descarta a metade da esquerda
            } else {
                fim = meio - 1; // descarta a metade da direita
            }
        }

        System.out.println("Busca binaria: nao achou (" + passos + " passos)");
        return -1;
    }
}
