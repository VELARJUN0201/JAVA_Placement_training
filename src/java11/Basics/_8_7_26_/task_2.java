package java11.Basics._8_7_26_;
import java.util.Scanner;
public class task_2 {
    public static  void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Department code (1-4) :");
        int n = sc.nextInt();
        switch (n){
            case 1:
                System.out.println("CSE");
                break;
            case 2:
                System.out.println("AIDS");
                break;
            case 3:
                System.out.println("EEE");
                break;
            case 4:
                System.out.println("ECE");
                break;
            default:
                System.out.println("invalid input");
        }
    }
}
