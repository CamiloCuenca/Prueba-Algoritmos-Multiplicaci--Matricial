public class Main {

    public static void main(String[] args) {

        Navi n = new Navi();
        NaviOnArray naviOnArray = new NaviOnArray();

        /*
         * int[][] A = { { 1, 2, 3 }, { 4, 5, 6 } };
         * int[][] B = { { 7, 8 }, { 9, 10 }, { 11, 12 } };
         */

        /*
         * Matriz 3x3 y 3x3
         * int[][] A = {
         * {1, 2, 3},
         * {4, 5, 6},
         * {7, 8, 9}
         * };
         * int[][] B = {
         * {9, 8, 7},
         * {6, 5, 4},
         * {3, 2, 1}
         * };
         * 
         */

        /*
         * Matriz 4x4 y 4x4
         * int[][] A = {
         * {1, 2, 3, 4},
         * {5, 6, 7, 8},
         * {9, 10, 11, 12},
         * {13, 14, 15, 16}
         * };
         * int[][] B = {
         * {16, 15, 14, 13},
         * {12, 11, 10, 9},
         * {8, 7, 6, 5},
         * {4, 3, 2, 1}
         * };
         * 
         * 
         * /*
         * Matriz 5x5 y 5x5
         * int[][] A = {
         * {1, 1, 1, 1, 1},
         * {2, 2, 2, 2, 2},
         * {3, 3, 3, 3, 3},
         * {4, 4, 4, 4, 4},
         * {5, 5, 5, 5, 5}
         * };
         * int[][] B = {
         * {5, 4, 3, 2, 1},
         * {1, 2, 3, 4, 5},
         * {5, 4, 3, 2, 1},
         * {1, 2, 3, 4, 5},
         * {5, 4, 3, 2, 1}
         * };
         */

        int[][] A = {
                { 1, 1, 1, 1, 1 },
                { 2, 2, 2, 2, 2 },
                { 3, 3, 3, 3, 3 },
                { 4, 4, 4, 4, 4 },
                { 5, 5, 5, 5, 5 }
        };
        int[][] B = {
                { 5, 4, 3, 2, 1 },
                { 1, 2, 3, 4, 5 },
                { 5, 4, 3, 2, 1 },
                { 1, 2, 3, 4, 5 },
                { 5, 4, 3, 2, 1 }
        };

        // Medir tiempo Navi.naivStandard
        long inicio1 = System.nanoTime();
        int[][] resultado = n.naivStandard(A, B);
        long fin1 = System.nanoTime();
        System.out.println("Tiempo Navi.naivStandard: " + (fin1 - inicio1) + " ns");

        // Imprimir resultado
        for (int[] fila : resultado) {
            for (int valor : fila) {
                System.out.print(valor + " ");
            }
            System.out.println();
        }

        // Medir tiempo NaviOnArray.naivStandard2
        long inicio2 = System.nanoTime();
        int[][] resultado2 = naviOnArray.naivStandard2(A, B);
        long fin2 = System.nanoTime();
        System.out.println("Tiempo NaviOnArray.naivStandard2: " + (fin2 - inicio2) + " ns");

        // Imprimir resultado
        for (int[] fila : resultado2) {
            for (int valor : fila) {
                System.out.print(valor + " ");
            }
            System.out.println();
        }
    }
}
