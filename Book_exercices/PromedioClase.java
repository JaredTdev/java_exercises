package Book_exercices;

import java.util.Scanner;

public class PromedioClase {

    public static void main(String[] args) {
        // Crea objeto Scanner para obetener la entrada de la ventana de comandos
        Scanner entrada = new Scanner(System.in);

        // Fase de inicializacion
        int total = 0; // inicializa la suma de calificaciones introducidas por el usuario
        int contadorCalificaciones = 0; // inicializa # de calificacion a introducir a continuacion

        // fase de procesamiento
        // pide entrada y lee calificacion del usuario
        System.out.print("Escriba la calificacion 0 -1 para terminar: ");
        int calificacion = entrada.nextInt();

        // itera hasta recibir el valor centinela del usuario
        while (calificacion != -1) {
            total = total + calificacion; // suma calificacion al total
                contadorCalificaciones = contadorCalificaciones + 1; // incrementa elñ contador

                // pide entrada y lee la siguiente calificacion del usuario
                System.out.print("escriba la calificacion o -1 para terminar: ");
                calificacion = entrada.nextInt();
                
                // fase de terminacion
                // si el usuario introdujo al menos una calificacion
                if (contadorCalificaciones != 0) {
                    // usa numero con punto decimal para calcular promedio de calificaciones
                    double promedio = (double) total / contadorCalificaciones;

                    // muestra total y promedio (con dos digitos de precision)
                    System.out.printf("%nEl total de las %d calificaciones introducidas es %d%n",
                     contadorCalificaciones, total);
                     System.out.printf("El promedio de la Clase es %.2f%n", promedio);
                }
                else // no se introdujeron calificaciones, por lo que se muestra el mensaje apropiado
                    System.out.println("No se introdujeron calificaciones");
            
        }

    }

}
