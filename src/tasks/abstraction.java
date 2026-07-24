package tasks;

import java.util.Scanner;

abstract class payment{
   static double amount = 34000;
    abstract void pay(double amount);
    abstract void refund(double amount);
    void payment_status(){
        System.out.println("trasaction done :\n current balance: "+amount );

    }
}
class creditcard extends payment{
    void pay(double amount){
        this.amount+=amount;
    }
    void refund(double amount){
        this.amount-=amount;
    }
}
class upi extends payment{
    void pay(double amount){
        this.amount+=amount;
    }
    void refund(double amount){
this.amount-=amount;
    }
}
class net_banking extends payment{
    void pay(double amount){
        this.amount+=amount;
    }
    void refund(double amount){
        this.amount-=amount;
    }
}
public class abstraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        upi p = new upi();
        creditcard c = new creditcard();
        net_banking n = new net_banking();
        int choice = 0;
        do {
            System.out.println("Payment menu");
            System.out.println("1. Pay");
            System.out.println("2. Refund");
            System.out.println("3. balance");
            System.out.println("4.Exit");
            System.out.println("Select an option : ");
            choice = sc.nextInt();
            switch (choice) {
                case 1: {
                    System.out.println("Enter amount to pay");
                    double amount = sc.nextDouble();
                    System.out.println("select payment method");
                    System.out.println("1.creditcard");
                    System.out.println("2.upi");
                    System.out.println("3.netbanking");
                    System.out.println("Enter your choice");
                    int choice2 = sc.nextInt();
                    switch (choice2) {
                        case 1:

                            p.pay(amount);
                            p.payment_status();
                            break;
                        case 2:

                            c.pay(amount);
                            c.payment_status();
                            break;
                        case 3:

                            n.pay(amount);
                            n.payment_status();
                            break;
                            default:
                                System.out.println("Invalid choice");
                                break;
                    }
                    break;
                }
                case 2:{
                    System.out.println("Enter amount to refund");
                    double amount = sc.nextDouble();
                    System.out.println("select payment method");
                    System.out.println("1.creditcard");
                    System.out.println("2.upi");
                    System.out.println("3.netbanking");
                    System.out.println("Enter your choice");
                    int choice2 = sc.nextInt();
                    switch (choice2) {
                        case 1:

                            p.refund(amount);
                            p.payment_status();
                            break;
                        case 2:

                            c.refund(amount);
                            c.payment_status();
                            break;
                        case 3:

                            n.refund(amount);
                            n.payment_status();
                            break;
                        default:
                            System.out.println("Invalid choice");
                            break;
                    }
                    break;
                }
                case 3:
                    System.out.println("Current balance : "+p.amount);
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }

        }while (choice != 4);
        System.out.println("Bye!");
    }
}

