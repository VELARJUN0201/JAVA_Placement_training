package java11.Basics.advanced_1;
import java.util.*;
public class task_6 {
    public  static  void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a=10;
        int b=20;
        System.out.println("Enter an operator : ");
        char op = sc.next().charAt(0);

        switch (op){
            case '+':
                System.out.println("Addition : "+(a+b));
                break;
            case '-':
                System.out.println("Subtraction : "+(a-b));
                break;
            case '*':
                System.out.println("Multiplying : "+(a*b));
                break;
            case '/':
                System.out.println("Division : "+(a/b));
                break;
            case '%':
                System.out.println("Modulus : "+(a%b));
                break;
            default:
                System.out.println("invalid operator");

        }
    }
}
