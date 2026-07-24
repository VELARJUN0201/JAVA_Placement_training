package java11.Basics.loops.FOR;

public class sumof1to10 {
        public static void main(String[] args) {
            System.out.println("Printing sum of numbers from 1 - 10");
            int num = 1;
            for (int i = 2; i <=10; i++) {

                System.out.println(num+" + "+(i)+" = "+(num+=i));
            }

        }
    }

