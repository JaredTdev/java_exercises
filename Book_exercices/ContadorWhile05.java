package Book_exercices;

// Repeticion controlada con contador, con la instruccion de repeticion while.
public class ContadorWhile05 {

    public static void main(String[] args) {
        
        int contador = 0;
        /* 
        while (contador <= 10) {
            System.out.printf("%d ", contador);
            ++contador; // incrementa la variable de control
        }
        */
        while (++contador <= 10) {
            System.out.printf("%d ", contador);
        }

        System.out.println();

    }
}
