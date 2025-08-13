public class Navi {
    public int auxiliar;

    public int[][] naivStandard(int[][] A, int[][] B) {

        // Verificar que se puedan multiplicar
        if (A[0].length != B.length) {
            throw new IllegalArgumentException("Las matrices no son multiplicables: columnas de A != filas de B");
        }

        int[][] matriz = new int[A.length][B[0].length];

        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < B[0].length; j++) {
                auxiliar = 0;
                for (int k = 0; k < B.length; k++) {
                    auxiliar += A[i][k] * B[k][j];
                }
                matriz[i][j] = auxiliar;
            }
        }

        return matriz;
    }
}
