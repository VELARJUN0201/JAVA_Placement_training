package java11.Basics.strings;

import java.util.Scanner;
import java.lang.StringBuffer;
public class String_reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        StringBuffer sb = new StringBuffer(str);
        StringBuffer str_r = sb.reverse();
        System.out.println("Your Reversed string is : "+str_r);
    }
}
