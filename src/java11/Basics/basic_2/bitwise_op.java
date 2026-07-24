package java11.Basics.basic_2;

public class bitwise_op {
    public static  void main(String[] args){
        int a = 2;
        int b=5;
        System.out.println("a & b : " + (a & b));
        System.out.println("a | b : " + (a | b));
        System.out.println("a ^ b : " + (a ^ b));
        System.out.println("~ a : " + (~a));
        System.out.println("b >> 2 : " + (b>>2));
        System.out.println("b >>> 2 : " + (b>>>2));
    }
}
