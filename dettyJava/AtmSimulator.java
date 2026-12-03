import java.util.Scanner;

public class AtmSimulator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int balance = 1000;
        int choice = 0;
        int amount;

        while (choice != 4) {

            System.out.println("chose option 1. Deposit");
            System.out.println("chose option 2. Withdraw");
            System.out.println("chose option 3. Check Balance");
            System.out.println("chose option 4. Exit");

            System.out.print("Chose an option: ");
            choice = input.nextInt();


            if (choice == 1) {

                System.out.print("Enter amount to deposit: ");
                amount = input.nextInt();

                if (amount > 0) {

                    balance = balance + amount;

                    System.out.println("Deposit successful!");
                    System.out.println("Your new balance is: " + balance);

                } else {

                    System.out.println("Invalid deposit amount!");

                }

            }

            else if (choice == 2) {

                System.out.print("Enter amount to withdraw: ");
                amount = input.nextInt();

                if (amount > 0 && amount <= balance) {

                    balance = balance - amount;

                    System.out.println("Withdrawal successful!");
                    System.out.println("Your new balance is: " + balance);

                } else {

                    System.out.println("Invalid amount or insufficient balance!");

                }

            }

            else if (choice == 3) {

                System.out.println("Your current balance is: " + balance);

            }

            else if (choice == 4) {

                System.out.println("Thank you for using our ATM.");
                System.out.println("Goodbye!");

            }

            else {

                System.out.println("Invalid option. Please select between 1 and 4.");

            }

        }

    }

}
