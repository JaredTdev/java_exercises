/*
    *Crear programa que nos pida capturar numeros positivos.
    *Calcular la media o promedio de esos numeros.
 */

import java.util.Scanner;

public class EntradaPositivosPromedioE05 {

    public static void main(String[] args) {
        
        int num = 0;
        int suma = 0;
        int cantidadNmeros = 0;
        double media = 0;

        // creamos un objeto escaner para leer lo que introducimos con el teclado.
        Scanner sc = new Scanner(System.in);
            System.out.println("Introduce un numero(Positivo): ");
            // almacenamos en la variable num lo que introduzcamos con el teclado.
            num = sc.nextInt();

            // el programa se va a ejecutar si el numero que se introdujo es mayor que 0.
            while (num > 0) {

                suma = suma + num;
                cantidadNmeros++;

                
            }
    }

}
