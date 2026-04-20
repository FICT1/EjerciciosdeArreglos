package ni.edu.ni;
//Dado un arreglo de números, encuentra
// el valor más grande dentro del arreglo sin usar funciones predefinidas.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el tamaño del arreglo: ");
        int n = sc.nextInt();
        int[] arreglo = new int[n];
        System.out.println("Ingrese los elementos del arreglo:");
        for (int i = 0; i < n; i++) {
            arreglo[i] = sc.nextInt();
        }
        if (n == 0) {
            System.out.println("El arreglo está vacío.");
            return;
        }
        int max = arreglo[0];
        for (int i = 1; i < arreglo.length; i++) {
            if (arreglo[i] > max) {
                max = arreglo[i];
            }
        }
        System.out.println("El valor más grande es: " + max);
        sc.close();
    }
}
