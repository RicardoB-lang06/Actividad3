public class Sudoku {

    static int N = 9; // tamaño del tablero

    // Método de backtracking
    public static boolean resolverSudoku(int[][] tablero) {
        int fila = -1;
        int columna = -1;
        boolean vacio = false;

        // Buscar una celda vacía
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (tablero[i][j] == 0) {
                    fila = i;
                    columna = j;
                    vacio = true;
                    break;
                }
            }
            if (vacio) break;
        }

        // Si no hay celdas vacías, Sudoku resuelto
        if (!vacio) return true;

        for (int num = 1; num <= 9; num++) {
            if (esValido(tablero, fila, columna, num)) {
                tablero[fila][columna] = num; // colocar el número

                // Llamada recursiva
                if (resolverSudoku(tablero)) {
                    return true;
                }

                // Backtracking: deshacer el número si falla
                tablero[fila][columna] = 0;
            }
        }

        return false;
    }

    public static boolean esValido(int[][] tablero, int fila, int columna, int num) {
        for (int i = 0; i < N; i++) {
            if (tablero[fila][i] == num || tablero[i][columna] == num) return false;
        }

        int inicioFila = fila - fila % 3;
        int inicioColumna = columna - columna % 3;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[inicioFila + i][inicioColumna + j] == num) return false;
            }
        }

        return true;
    }

    public static void imprimirTablero(int[][] tablero) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] tablero = {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };

        if (resolverSudoku(tablero)) {
            System.out.println("Sudoku resuelto:");
            imprimirTablero(tablero);
        } else {
            System.out.println("No se puede resolver el Sudoku");
        }
    }
}