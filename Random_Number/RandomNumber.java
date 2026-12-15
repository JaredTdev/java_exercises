package Random_Number;

import java.util.Random;

public class RandomNumber {

    public static void main(String[] args) {
        
        Random random = new Random();

        int number;

        number = random.nextInt(1, 56);
        System.out.println(number);
    }
    
}
