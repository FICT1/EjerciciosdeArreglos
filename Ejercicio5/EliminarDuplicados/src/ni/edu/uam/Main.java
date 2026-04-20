package ni.edu.uam;
//Dado un arreglo con valores repetidos,
// genera un nuevo arreglo que contenga solo elementos únicos.
public class Main {
    public static void main(String[] args) {
        int[] arreglo = {1, 2, 2, 3, 4, 4, 5};

        int[] temp = new int[arreglo.length];
        int contador = 0;

        for (int i = 0; i < arreglo.length; i++) {
            boolean repetido = false;

            for (int j = 0; j < contador; j++) {
                if (arreglo[i] == temp[j]) {
                    repetido = true;
                    break;
                }
            }

            if (!repetido) {
                temp[contador] = arreglo[i];
                contador++;
            }
        }

        int[] unicos = new int[contador];
        for (int i = 0; i < contador; i++) {
            unicos[i] = temp[i];
        }

        for (int i = 0; i < unicos.length; i++) {
            System.out.print(unicos[i] + " ");
        }
    }
}