package java11.Basics._8_7_26_;
import java.util.Scanner;
public class task_3 {
    public static  void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the food index number (1-5) :");
        int n = sc.nextInt();
        switch (n){
            case 1:
                System.out.println("idly");
                break;
            case 2:
                System.out.println("dosa");
                break;
            case 3:
                System.out.println("pongal");
                break;
            case 4:
                System.out.println("chapathi");
                break;
            case 5:
                System.out.println("poori");
                break;
            default:
                System.out.println("invalid input");
        }
    }
}

