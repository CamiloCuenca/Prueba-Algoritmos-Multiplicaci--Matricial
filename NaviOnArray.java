public class NaviOnArray {
    public int[][] naivStandard2(int[][] A, int[][] B) {

        int[][] matriz = new int[A.length][B[0].length];
        if (A[0].length == B.length) {

            for (int i = 0; i < A.length; i++) {

                for (int j = 0; j < B[0].length; j++) {

                    matriz[i][j] = 0;
                    for (int k = 0; k < B.length; k++) {

                        matriz[i][j] += (A[i][k] * B[k][j]);

                    }

                }

            }

        }
        return matriz;

    }
}
