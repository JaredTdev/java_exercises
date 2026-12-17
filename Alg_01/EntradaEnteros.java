// se usara un centinela para parar la entrada de datos

import java.util.Scanner;

public class EntradaEnteros {

    public static void main(String[] args) {
        
        int num = 0;
        int suma = 0;

        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("Introduce un numero: ");
            num = sc.nextInt(); // se guardan los datos capturados en scanner sc para utilizar num con el valor introducido.
            suma = suma + num; // se guarda la suma mas la suma de num por si se siguen introduciendo datos.
            
        } while(num != 0);
            System.out.println("La suma de todos los numeros es: " + suma);
    }

}
