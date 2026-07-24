package java11.Basics._9_7_26_;

import java.util.Scanner;

public class task3_login {
    public  static  void  main(String[] args){
        Scanner sc = new Scanner(System.in);
        String id = "User";
        String p_w = "root";
        boolean fact = true;
        do {
            System.out.print("Enter Username :");
            String u_n = sc.nextLine();
            System.out.print("Enter Password :");
            String p = sc.nextLine();

            if (id.equals(u_n) && p_w.equals(p)) {
                System.out.println("Login Successful............!");
                fact = false;
            } else {
                System.out.println("Username or password incorrect, please enter correct details. ");
            }
        }while(fact);
    }
}
