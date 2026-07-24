package java11.Basics.Arrays;
import java.util.*;
public class total {
    public static  void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int total =0;
        int mark[] = new int[5];
        for(int i=0;i<mark.length;i++){
            System.out.print("Enter Mark "+(i+1)+" : ");
            mark[i]=sc.nextInt();
            total+=mark[i];
        }
        System.out.println("Your Total mark is : "+total);
        System.out.println("Your Average mark is : "+ (double)total/mark.length);
    }
}
