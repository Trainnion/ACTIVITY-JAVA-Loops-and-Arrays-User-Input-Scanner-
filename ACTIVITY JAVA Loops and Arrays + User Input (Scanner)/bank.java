import java.util.Scanner;

public class bank {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] options = { "Inquire", "Deposit", "Withdraw", "Exit" };
        int choosedOption = 0;
        int balance = 0;
        int deposit = 0;
        int withdraw = 0;

        System.out.println("Banking App\nBy: John Lloyd C. Gutib\nSection B\n8:00PM - 9:00PM");

        while (true) {

            // Introductory words
            System.out.println("\nWelcome to the Floptropica Banking App\n");
            // showing the options + getting user input
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ". " + options[i]);
            }
            System.out.print("Input: ");
            // CHECKS FOR NON INT INPUTS
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid Input: Choose the number of your desired service");
                scanner.next();
                System.out.print("Input: ");
            }
            choosedOption = scanner.nextInt();

            // FUNCTIONS OF THE OPTIONS: Inquire
            if ((choosedOption - 1) == 0) {
                clearScreen();
                System.out.println("INQUIRE\nBank Account Information");
                System.out.println("Account Balance: P" + balance + "\n");
            }

            // FUNCTIONS OF THE OPTIONS: Deposit
            else if ((choosedOption - 1) == 1) {
                clearScreen();
                System.out.println("\nDEPOSIT");
                System.out.print("Enter Amount: P");
                // CHECKS FOR NON INT INPUTS
                while (!scanner.hasNextInt()) {
                    System.out.println("Invalid Input!");
                    scanner.next();
                    System.out.print("Enter Amount: P");
                }

                deposit = scanner.nextInt();

                if (deposit <= 0) {
                    System.out.println("Invalid: Negative amount");
                }

                else {
                    balance += deposit;
                    System.out.println("\nDeposit: Successful\n\n" +
                            "Deposited amount: P" + deposit + "\nBalance: P" + balance);
                }

            }

            // FUNCTIONS OF THE OPTIONS: Withdraw
            else if ((choosedOption - 1) == 2) {
                clearScreen();
                System.out.println("WITHDRAW");
                System.out.print("Enter Amount: P");

                // CHECKS FOR NON INT INPUTS
                while (!scanner.hasNextInt()) {
                    System.out.println("Invalid Input!");
                    scanner.next();
                    System.out.print("Enter Amount: P");
                }

                withdraw = scanner.nextInt();

                if (withdraw <= 0) {
                    System.out.println("Invalid: Negative amount");

                } else if (withdraw > balance) {
                    System.out.println("Error: Balance Insufficient");

                } else {
                    balance -= withdraw;
                    System.out.println("\nWithdraw: Successful!\n" +
                            "Withdrawed amount: P" + withdraw + "\nBalance: P" + balance);
                }
            }

            // FUNCTIONS OF THE OPTIONS: Exit
            else if ((choosedOption - 1) == 3) {
                System.out.println("Thank you, dear customer. It was an honor to serve you!");
                break;
            }

            // Checks for invalid input and loop back to the main menu
            else {
                System.out.println("\n INVALID INPUT!");
            }

        } // brace for the first "WHILE"

        // DON'T TOUCH THESE BRACES AT ALL COST!!
    }

    // Method to clear screen
    public static void clearScreen() {
        try {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

}
