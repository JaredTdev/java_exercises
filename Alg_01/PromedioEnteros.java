/*
    * El programa pedira 10 numeros enteros.
    * Mostrara el promedio de los que sean negativos.
    * Tambien el promedio de los positivos.
    * Y nos dira cuantos ceros fueron ingresados.
 */

import java.util.Scanner;

public class PromedioEnteros {

    public static void main(String[] args) {
        
        int num = 0;
        int cantidadNegativos = 0;
        int cantidadPositivos = 0;
        int sumaNegativos = 0;
        int sumaPositivos = 0;
        int cantidadCeros = 0;
        double promedioPositivos = 0;
        double promedioNegativos = 0;
        int k = 0;

        Scanner scanner = new Scanner(System.in);

        while (k<10) {

            System.out.println("introduce un numero: ");
            num = scanner.nextInt();
            if (num == 0) {
                cantidadCeros++;
            }
            else if (num > 0) {
                cantidadPositivos++;
                sumaPositivos += num; // sumaPositivos = sumaPositivos + num;
            }
            else {
                cantidadNegativos++;
                sumaNegativos += num; // sumaNegativos = sumaNegativos + num;
            }
            

            k++; // para incrementar el valor de k.
        }

        if (cantidadPositivos == 0) {
            System.out.println("No se puede realizar el promedio.");
        }
        else {
            promedioPositivos = sumaPositivos / cantidadPositivos;
            System.out.println("El promedio de los positivos es: " + promedioPositivos);
        }

        if (cantidadNegativos == 0) {
            System.out.println("No se puede realizar el promedio de los negativos.");
        }
        else {
            promedioNegativos = sumaNegativos / cantidadNegativos;
            System.out.println("El promedio de los negativos es: " + promedioNegativos);
        }
        System.out.println("La cantidad de ceros fue: " + cantidadCeros);

    }

}
