package java11.Basics._8_7_26_;

import java.util.Scanner;

public class task_4{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 10000;
        double amount;
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Current Balance: ₹" + balance);
                break;

            case 2:
                System.out.print("Enter amount to deposit: ₹");
                amount = sc.nextDouble();
                balance += amount;
                System.out.println("Deposit Successful.");
                System.out.println("Updated Balance: ₹" + balance);

                break;

            case 3:
                System.out.print("Enter amount to withdraw: ₹");
                amount = sc.nextDouble();

                if (amount <= balance && amount > 0) {
                    balance -= amount;
                    System.out.println("Withdrawal Successful.");
                    System.out.println("Remaining Balance: ₹" + balance);
                } else if (amount > balance) {
                    System.out.println("Insufficient Balance.");
                } else {
                    System.out.println("Invalid amount.");
                }
                break;

            case 4:
                System.out.println("Thank you for using the ATM.");
                break;

            default:
                System.out.println("Invalid Choice! Please try again.");
        }

    }
}
