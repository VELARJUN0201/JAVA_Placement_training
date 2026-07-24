package java11.Basics._8_7_26_;
import java.util.Scanner;
public class task_5 {
    public  static  void  main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the colour of the traffic light (R,Y,G) :");
        char n =sc.next().charAt(0);
        switch(n){
            case ('R'):
                System.out.println("Stop");
                break;
            case 'Y':
                System.out.println("Ready");
                break;
            case 'G':
                System.out.println("Go");
                break;
            default:
                System.out.println("invalid input");
        }
    }
}
