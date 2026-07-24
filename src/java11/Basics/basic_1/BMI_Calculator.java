package java11.Basics.basic_1;

import java.util.Scanner;

public class BMI_Calculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("-------------------------------------------");
        System.out.println("            BMI Calculator");
        System.out.println("-------------------------------------------");
        System.out.print("\nEnter Your Weight(Kg) :");
        float w=sc.nextFloat();
        System.out.print("Enter Your Height(Cm) :");
        float h=sc.nextFloat();
        float m= h/100;

        float B = w/(m*m);
        int BMI = (int)B;
        System.out.println("Your BMI Value Is : "+ BMI);
    }
}
