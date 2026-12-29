import java.util.Scanner;

public class BankingProgram {

    public static void main(String[] args) {
        // Declare variables
        Scanner scanner = new Scanner(System.in);
        double balance;
        boolean isRunnig = true;
        int choice;

        // DISPLAY MENU
        while (isRunnig) {
        
            System.out.println("***********************");
            System.out.println("BANKING PROGRAM");
            System.out.println("***********************");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("***********************");

            System.out.print("Enter your choice (1-4): ");
            choice = scanner.nextInt();

            // GET AND PROCESS USERS CHOICE
            switch (choice) {
                case 1 -> System.out.println("SHOW BALANCE");
                case 2 -> System.out.println("DEPOSIT");
                case 3 -> System.out.println("WITHDRAW");
                case 4 -> isRunnig = false;
                default -> System.out.println("INVALID CHOICE");
            }
        }

        

        

        // deposit()

        // withdraw()

        // EXIT MESSAGE

        scanner.close();
    }

    // showBalance()
    static void showBalance(double balance){
        System.out.printf("$%f", balance);
    }
    
}
