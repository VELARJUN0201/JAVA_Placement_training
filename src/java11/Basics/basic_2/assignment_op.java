package java11.Basics.basic_2;

public class assignment_op {
    public static void main(String [] args) {
        int a = 100;
        int b = 0;
        System.out.println("Assignment : " + (b=a));
        System.out.println("Addition equal to : " + (a+=20));
        System.out.println("Subtraction equal to: " + (a-=20));
        System.out.println("Multiplication equal to: " + (a*=2));
        System.out.println("Division equal to : " + (a/=2));
        System.out.println("Modulus equal to : " + (a %=20));
    }
}
