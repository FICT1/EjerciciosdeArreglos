package ni.edu.uam;
//Escribe un programa que
// recorra un arreglo y cuente cuántos números pares contiene.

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
        int contadorPares = 0;
        for (int i = 0; i < n; i++) {
            if (arreglo[i] % 2 == 0) {
                contadorPares++;
            }
        }
        System.out.println("El número de elementos pares en el arreglo es: " + contadorPares);
    }
}
