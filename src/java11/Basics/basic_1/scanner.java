package java11.Basics.basic_1;

import java.util.Scanner;
public class scanner {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your course :");
        String course =sc.nextLine();
        System.out.println("Enter your name :");
        String name= sc.nextLine();
        System.out.println(name+", Welcome to Java "+course+"!!! ");
        System.out.println("Enter day :");
        int n = sc.nextInt();
        sc.nextLine();
        System.out.println("Day "+n);
        System.out.println("Enter what you learnt today :");
        String ler = sc.nextLine();
        System.out.println("Day one finished topics : "+ler);
    }
}
