package java11.Basics.advanced_1;
import java.util.Scanner;
public class task_5 {
    public  static  void  main(String[] args){
        Scanner sc = new Scanner(System.in);
        String id = "User";
        String p_w = "root";
        System.out.print("Enter Username :");
        String  u_n =sc.nextLine();
        System.out.print("Enter Password :");
        String p=sc.nextLine();

        if (id.equals(u_n) && p_w.equals(p)){
            System.out.println("Login Successful............!");
        }
        else{
            System.out.println("Username or password incorrect, please enter correct details. ");
        }
    }
}
