import java.util.Scanner;

public class BankingProgram {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        
        // Declare variables
        double balance = 0;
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
                case 1 -> showBalance(balance);
                case 2 -> balance += deposit(); // balance = balance + deposit();
                case 3 -> balance -= withdraw(balance); // balance = balance - withdraw(balance);
                case 4 -> isRunnig = false;
                default -> System.out.println("INVALID CHOICE");
            }
        }
        // EXIT MESSAGE
        System.out.println("***********************");
        System.out.println("Thank you! have a nice day!");
        System.out.println("***********************");

        scanner.close();
    }

    // showBalance()
    static void showBalance(double balance){
        System.out.println("***********************");
        System.out.printf("$%.2f\n", balance);
    }
    
    // deposit()
    static double deposit(){

        double amount;

        System.out.print("Enter an amount to be deposited: ");
        amount = scanner.nextDouble();

        if (amount < 0) {
            System.out.println("Amount can't be negative");
            return 0;
        }
        else {
            return amount;
        }

    }

    // withdraw()
    static double withdraw(double balance){
        
        double amount;

        System.out.print("Enter amount to be withdraw: ");
        amount = scanner.nextDouble();

        if (amount > balance) {
            System.out.println("INSUFICIENT FUNDS!");
            return  0;
        }
        else if (amount < 0) {
            System.out.println("Amount cant't be negative");
            return 0;
        }
        else {
            return amount;
        }

    }


}
