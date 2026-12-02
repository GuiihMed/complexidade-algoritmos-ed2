public class VerificarDuplicados {

    // O(n^2): compara cada elemento com todos os seguintes
    public static boolean temRepetido(int[] v) {
        long comp = 0;

        for (int i = 0; i < v.length; i++) {
            for (int j = i + 1; j < v.length; j++) {
                comp++;
                if (v[i] == v[j]) {
                    System.out.println("Duplicados: achou repetido em " + comp + " comparacoes");
                    return true;
                }
            }
        }

        System.out.println("Duplicados: nenhum repetido (" + comp + " comparacoes)");
        return false;
    }
}
