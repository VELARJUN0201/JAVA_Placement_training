package java11.Basics.advanced_1;
import  java.util.Scanner;
public class task_1 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter An Number :");
        int num = sc.nextInt();
        if(num>0){
            System.out.println("positive");
        }
        else if(num<0){
            System.out.println("negative");
        }
        else{
            System.out.println("Zero");
        }
    }
}
