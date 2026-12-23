package Book_exercices;

import java.util.Scanner;

public class Analisis {

    public static void main(String[] args) {
        
        // crea objeto scanner para obtener la entrada de la ventana de comandos
        Scanner entrada = new Scanner(System.in);

        // inicializacion de las variables en declaraciones
        int aprobados = 0;
        int reprobados = 0;
        int numEstudiantes = 1;

        
        // procesa 10 estudiantes, usando ciclo controlado por contador
        while (numEstudiantes <= 0) {
            System.out.println("Introduzca el resultado del examen(1 = aprobado, 2 = reprobado): ");
            // recibe como entrada el siguiente resultado del examen
            int resultado = entrada.nextInt();
        }
    }

}
