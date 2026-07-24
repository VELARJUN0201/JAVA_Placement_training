package tasks;
import java.lang.Exception;
import java.util.Scanner;
public class errorcorrection {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number 1 (Dividend) : ");
        int num1 = input.nextInt();
        System.out.print("Enter number 2 (Divisor) : ");
        int num2 = input.nextInt();

            try {
                double m = (double) num1 / num2;
                System.out.println(m);
            } catch (ArithmeticException e) {
                System.out.println(e);

            }

    }
}
