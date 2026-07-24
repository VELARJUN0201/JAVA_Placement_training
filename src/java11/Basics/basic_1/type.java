package java11.Basics.basic_1;

public class type {
    public static void main(String[] args) {
        int num1 = 40;
        double num2 = num1;

        System.out.println("int - double :" + num2);

        double num3 = 0;
        int num4 = (int) num3;

        System.out.println("double - int :" + num4);
    }
}
