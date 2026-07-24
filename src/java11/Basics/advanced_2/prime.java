package java11.Basics.advanced_2;
import java.util.Scanner;
public class prime {
    public  static  void  main(String[] args){
        Scanner sc = new Scanner(System.in);
        boolean is_prime = true;
        System.out.print("Enter An Number : ");
        int num = sc.nextInt();
        for(int i = 2 ; i<=Math.sqrt(num);i++){
            if(num%i==0){
                is_prime=false;
                break;
            }
        }
        System.out.println("The Given Number "+num+" is "+((is_prime)?"a Prime Number":"Not a Prime Number"));
    }
}
