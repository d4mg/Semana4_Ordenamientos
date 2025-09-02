import java.util.Random;
import java.util.Arrays;

public class ejercicioClase {
    public static void main(String[] args) {
        int[] numeros = new int[100];
        Random rand = new Random();

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = rand.nextInt(100);
        }

        int[] arrBurbuja = Arrays.copyOf(numeros, numeros.length);
        int[] arrSeleccion = Arrays.copyOf(numeros, numeros.length);
        int[] arrInsercion = Arrays.copyOf(numeros, numeros.length);

        long inicio = System.nanoTime();
        burbuja(arrBurbuja);
        long fin = System.nanoTime();
        System.out.println("Burbuja: " + (fin - inicio) + " ns");

        inicio = System.nanoTime();
        seleccion(arrSeleccion);
        fin = System.nanoTime();
        System.out.println("Selección: " + (fin - inicio) + " ns");

        inicio = System.nanoTime();
        insercion(arrInsercion);
        fin = System.nanoTime();
        System.out.println("Inserción: " + (fin - inicio) + " ns");
    }

    static void burbuja(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    static void seleccion(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
    }

    static void insercion(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
}