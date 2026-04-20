package ni.edu.uam;
//Crea un arreglo de números y
// escribe un programa que calcule la suma total de todos sus elementos.
public class Main {
    public static void main(String[] args) {
        int [] arreglo = {1, 2, 3, 4, 5};
        int suma = 0;
        for (int i = 0; i < arreglo.length; i++) {
            suma += arreglo[i];
        }
        System.out.println("La suma total de los elementos del arreglo es: " + suma);
    }
}
