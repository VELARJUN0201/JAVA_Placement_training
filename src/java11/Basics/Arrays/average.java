package java11.Basics.Arrays;

import java.util.Scanner;

public class average {
    public static  void main(String[] args)
    {
    Scanner sc = new Scanner(System.in);
    int mark[] = new int[5];
    for(int i=0;i<5;i++){
        System.out.print("Enter Mark "+(i+1)+" : ");
        mark[i]=sc.nextInt();
    }
    int total =0;
    for(int i =0;i<mark.length;i++){
        total+=mark[i];
    }
    System.out.println("Your Average mark is : "+ (double)total/mark.length);
}
}
