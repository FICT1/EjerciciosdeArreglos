package ni.edu.uam;

//Crea un programa que invierta
// el orden de los elementos de un arreglo sin usar métodos ya existentes.

public class Main {
    public static void main(String[] args) {
        int[] arreglo = {1, 2, 3, 4, 5};
        int[] arregloInvertido = new int[arreglo.length];

        for (int i = 0; i < arreglo.length; i++) {
            arregloInvertido[i] = arreglo[arreglo.length - 1 - i];
        }

        System.out.println("Arreglo original:");
        for (int num : arreglo) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.println("Arreglo invertido:");
        for (int num : arregloInvertido) {
            System.out.print(num + " ");
        }
    }
}
