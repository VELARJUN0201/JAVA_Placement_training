package java11.Basics.strings;
import java.util.Scanner;
public class string_task_methods {
    public static  void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an string : ");
        String str = sc.nextLine();
        System.out.println("Length of the String is : "+str.length());
        System.out.println("First Character in String is : "+str.charAt(0));
        System.out.println("String in UpperCase : "+str.toUpperCase());
        System.out.println("String in Lowercase : "+str.toLowerCase());
        System.out.println("is the String equal to \"Java\" : "+str.equals("Java"));
        System.out.println("is the String equal to \"Java\" (ignoring case) : " +str.equalsIgnoreCase("Java"));
        System.out.println("Does the String has the word \"pro\" in it :"+str.contains("pro"));
        System.out.println("Substring of the String :"+str.substring(2));
        System.out.println("Changed string :"+str.replace("a","@").trim());

    }
}
