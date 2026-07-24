package java11.Basics._9_7_26_;

import java.util.Scanner;

public class task2_password {
    public  static  void  main(String[] args){
        Scanner sc = new Scanner(System.in);
        String p_w = "root";
        String p;
        System.out.println("Welcome , Arjun..........!");
        do{
        System.out.print("Enter Password :");
        p=sc.nextLine();

        if (p_w.equals(p)){
            System.out.println("Login Successful............!");
        }
        else{
            System.out.println("Password incorrect, please enter correct password. ");
        }
    }while(p_w.equals(p)==false);
    }
}
