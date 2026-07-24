package java11.Basics.basic_2;

public class logican_op {
    public static void main(String[] args) {
        boolean x = false;
        boolean y = true;
        int a =20,b=10,c = 5;
        System.out.println("Logical AND : "+(x && y));
        System.out.println("Logical OR : "+(x || y));
        System.out.println("Logical NOT : "+(!x));
        System.out.println();
        System.out.println("Logical AND : "+(a<b && a>c));
        System.out.println("Logical OR : "+(b<c || c<b));
        System.out.println("Logical NOT : "+(!(c>a)));


    }


}
