package java11._OOPS_;
import java.util.Scanner;
class calculator{
    int calculate(int a, int b){
        return a+b;
    }
    double calculate(double a, double b){
        return a-b;
    }
    long calculate(long a, long b){
        return a*b;
    }
    float calculate(float a, float b){
        if(b==0){
            System.out.println("Invalid input");
        }
        return a/b;
    }
}
public class data_calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        calculator obj = new calculator();
        System.out.println("1 ) Addition .");
        System.out.println("2 ) Subtraction .");
        System.out.println("3 ) Multiplication .");
        System.out.println("4 ) Division .");
        System.out.print("\nEnter your choice: ");
        int choice = input.nextInt();
        System.out.println();
        switch(choice){
            case 1:
                System.out.println("Enter the first number: ");
                int a = input.nextInt();
                System.out.println("Enter the second number: ");
                int b = input.nextInt();
                System.out.println("Result : "+obj.calculate(a, b));
                break;
            case 2:
                System.out.println("Enter the first number: ");
                double c = input.nextDouble();
                System.out.println("Enter the second number: ");
                double d = input.nextDouble();
                System.out.println("Result : "+obj.calculate(c, d));
                break;
            case 3:
                System.out.println("Enter the first number: ");
                long e = input.nextLong();
                System.out.println("Enter the second number: ");
                long f = input.nextLong();
                System.out.println("Result : "+obj.calculate(e, f));
                break;
            case 4:
                System.out.println("Enter the first number: ");
                float g = input.nextFloat();
                System.out.println("Enter the second number: ");
                float h = input.nextFloat();
                System.out.println("Result : "+obj.calculate(g, h));
                break;
            default:
                    System.out.println("Invalid choice");
                    break;
        }

    }

}
