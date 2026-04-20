package ni.edu.uam;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        int[] edades = new int [10];
        int edad;
        System.out.println("Ingrese las edades de 10 personas:");
        for (int i = 0; i < 10; i++) {
            edad = Integer.parseInt(JOptionPane.showInputDialog(null,
                    "Ingrese la edad #: "+(i+1)+": "));
            edades[i] = edad;
        }


        StringBuilder mensaje = new StringBuilder();
        for (int e: edades){
            if (e >= 18 && e <= 25) {
                mensaje.append(e).append(" \n");
            }
        }

        JOptionPane.showMessageDialog(null, mensaje.toString(),
                "Edades", JOptionPane.INFORMATION_MESSAGE);


    }

    //Mostrar las edades mayores a 18 Anos y menores a 25
}
