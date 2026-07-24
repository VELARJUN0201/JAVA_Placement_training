package java11.Basics.Arrays;

import java.util.Scanner;

public class max_ {
    public static  void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int mark[] = new int[5];
        int max = 0;
        for(int i=0;i<5;i++){
            System.out.print("Enter Mark "+(i+1)+" : ");
            mark[i]=sc.nextInt();
        }

        for(int i =0;i<mark.length;i++){
            if(mark[i]>max){
                max=mark[i];
            }
        }
        System.out.println("Maximum value is : "+max);
    }
}
