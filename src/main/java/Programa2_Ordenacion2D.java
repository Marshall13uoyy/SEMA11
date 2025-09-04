import java.util.Arrays; // Necesario si usamos Arrays.sort

public class Programa2_Ordenacion2D {

    // Método para imprimir la matriz
    public static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            System.out.println(Arrays.toString(fila));
        }
    }

    // Método que ordena una fila específica en orden ascendente
    public static void ordenarFila(int[][] matriz, int fila) {
        if (fila >= 0 && fila < matriz.length) {
            Arrays.sort(matriz[fila]); // ordena solo esa fila
        } else {
            System.out.println("La fila indicada no existe.");
        }
    }

    public static void main(String[] args) {
        // Declaración de una matriz 3x3
        int[][] matriz = {
            {9, 5, 3},
            {7, 1, 8},
            {4, 6, 2}
        };

        System.out.println("Matriz original:");
        imprimirMatriz(matriz);

        int filaAOrdenar = 1; // Ejemplo: ordenar la fila 1 (segunda fila)
        ordenarFila(matriz, filaAOrdenar);

        System.out.println("\nMatriz después de ordenar la fila " + filaAOrdenar + ":");
        imprimirMatriz(matriz);
    }
}
