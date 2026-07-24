package java11.Basics.Arrays;
import java.util.*;
public class user_input {
    public static  void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int mark[] = new int[5];
        for(int i=0;i<5;i++){
            System.out.println("Enter value "+(i+1)+" : ");
            mark[i]=sc.nextInt();
        }
    }
}
