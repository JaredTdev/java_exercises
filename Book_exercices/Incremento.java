package Book_exercices;
//Operadores de preincremento y postincremento

public class Incremento {

    public static void main(String[] args) {
        
        // demuestra el operador de postincremento
        int c = 5;
        System.out.printf("c antes de postincremento: %d%n", c); // imprime 5
        System.out.printf("         postincremento de c: %d%n", c++); // imprime 5
        System.out.printf(" c despues de postincremento: %d%n", c); // imprime 6

        System.out.println("*******************************");

        // demuestra el operador de preincremento
        c = 5;
        System.out.printf("c antes de preincremento: %d%n", c); // imprime 5
        System.out.printf("         preincremento de c: %d%n", ++c); // imprime 6
        System.out.printf(" c despues de preincremento: %d%n", c); // imprime 6
    }

}
