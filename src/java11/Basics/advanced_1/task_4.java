package java11.Basics.advanced_1;
import java.util.Scanner;
public class task_4 {
    public  static  void  main(String [] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter an Number :");
        int num = sc.nextInt();
        if(num%2==0){
            System.out.println(" It is a even number");
        }
        else{
            System.out.println("It is a odd number");
        }
    }
}
