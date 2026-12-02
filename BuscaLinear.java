public class BuscaLinear {

    // O(n): percorre o vetor do comeco ao fim procurando o valor
    public static int buscar(int[] v, int x) {
        int passos = 0;

        for (int i = 0; i < v.length; i++) {
            passos++;
            if (v[i] == x) {
                System.out.println("Busca linear: achou em " + passos + " passos");
                return i;
            }
        }

        System.out.println("Busca linear: nao achou (" + passos + " passos)");
        return -1;
    }
}
