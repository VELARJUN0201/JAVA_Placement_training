package java11.Basics.basic_1;

import java.util.Scanner;

public class banking_system {
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Account Holder name :");
        String name=sc.nextLine();
        System.out.print("Enter Account Number :");
        long ac=sc.nextLong();
        System.out.print("Enter Current Balance ₹:");
        float c_b=sc.nextFloat();
        System.out.print("Enter the Amount to Deposit ₹:");
        float d_a=sc.nextFloat();

        float n_b = c_b + d_a;

        System.out.println("-----------------------------------------------");
        System.out.println("           Account Details                     ");
        System.out.println("-----------------------------------------------");
        System.out.println("Account Holder Name : "+name);
        System.out.println("Account Number : "+ac);
        System.out.println("Current Balance : ₹"+c_b);
        System.out.println("Deposit Amount : ₹"+d_a);
        System.out.println("java.New Balance : ₹"+n_b);
        sc.close();
    }
}
