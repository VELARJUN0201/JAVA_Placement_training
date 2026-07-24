package java11.Basics.basic_1;

import java.util.Scanner;

public class marksheet {
    public static void main (String [] args){
        int m1,m2,m3,m4,m5,tot;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of Subjects :");
        sc.nextInt();
        System.out.println("Enter Your Marks");
        System.out.print("Object Oriented Programming :");
        m1=sc.nextInt();
        System.out.print("Data Structure :");
        m2=sc.nextInt();
        System.out.print("Discrete Mathematics :");
        m3=sc.nextInt();
        System.out.print("Foundation of Data Science :");
        m4=sc.nextInt();
        System.out.print("Digital Principles and Computer Organisation :");
        m5=sc.nextInt();

        System.out.println("\nTotal Marks : "+(m1+m2+m3+m4+m5)+"/500");


    }
}
