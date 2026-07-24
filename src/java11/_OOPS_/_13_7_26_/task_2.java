package java11._OOPS_._13_7_26_;
import java.util.Scanner;
public class task_2 {
    long factorial(long n){
        long result = 1;
        if(n!=0){
            result = n*factorial(n-1);
            }
        return result;
        }
    public static void main(String[] args) {
        task_2 obj = new task_2();
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the value of n to find the factorial : ");
        long n = input.nextLong();
        System.out.println("The Factorial of "+n+" is : "+obj.factorial(n));
    }
}

