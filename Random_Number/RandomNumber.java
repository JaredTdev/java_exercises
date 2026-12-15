package Random_Number;

import java.util.Random;

public class RandomNumber {

    public static void main(String[] args) {
        
        Random random = new Random();

        int number1;
        int number2;
        int number3;
        int number4;
        int number5;
        int number6;

        number1 = random.nextInt(1, 56);
        number2 = random.nextInt(1, 56);
        number3 = random.nextInt(1, 56);
        number4 = random.nextInt(1, 56);
        number5 = random.nextInt(1, 56);
        number6 = random.nextInt(1, 56);

        System.out.println(number1);
        System.out.println(number2);
        System.out.println(number3);
        System.out.println(number4);
        System.out.println(number5);
        System.out.println(number6);
        
    }
    
}
