package java11.Basics.strings;
import java.util.Scanner;
public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String st = sc.nextLine();
        String rev = "";
        for (int i = st.length() - 1; i >= 0; i--) {
            rev += st.charAt(i);
        }
        System.out.println("Reverse String: " + rev);
        if (st.equalsIgnoreCase(rev)) {
            System.out.println("the string is palindrome");
        } else {
            System.out.println("the string is not palindrome");
        }
    }
}
