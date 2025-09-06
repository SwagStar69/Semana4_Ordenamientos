import java.util.Random;

public class Semana4_Ordenamientos {

    // Método para generar array aleatorio
    public static int[] generarArray(int tamaño, int min, int max) {
        Random rand = new Random();
        int[] array = new int[tamaño];
        for (int i = 0; i < tamaño; i++) {
            array[i] = rand.nextInt(max - min + 1) + min;
        }
        return array;
    }

    // Algoritmo de burbuja
    public static void burbuja(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < n-i-1; j++) {
                if (arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    // Algoritmo de selección
    public static void seleccion(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n-1; i++) {
            int minIndex = i;
            for (int j = i+1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    // Algoritmo de inserción
    public static void insercion(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; ++i) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] arrOriginal = generarArray(100, 1, 100);

        // Copias de los arrays para no ordenar el original directamente
        int[] arrBurbuja = arrOriginal.clone();
        int[] arrSeleccion = arrOriginal.clone();
        int[] arrInsercion = arrOriginal.clone();

        long startTime, endTime;

        // Burbuja
        startTime = System.nanoTime();
        burbuja(arrBurbuja);
        endTime = System.nanoTime();
        System.out.println("Tiempo Burbuja: " + (endTime - startTime) + " nanosegundos");

        // Selección
        startTime = System.nanoTime();
        seleccion(arrSeleccion);
        endTime = System.nanoTime();
        System.out.println("Tiempo Selección: " + (endTime - startTime) + " nanosegundos");

        // Inserción
        startTime = System.nanoTime();
        insercion(arrInsercion);
        endTime = System.nanoTime();
        System.out.println("Tiempo Inserción: " + (endTime - startTime) + " nanosegundos");
    }
}
