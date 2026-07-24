package java11.Basics.Arrays;
import java.util.Scanner;
public class mini_task {
    public static  void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double total =0;
        double purchase[] = new double[5];
        for(int i=0;i<purchase.length;i++){
            System.out.print("Enter the amount spent in Purchase "+(i+1)+" : ₹");
            purchase[i]=sc.nextInt();
            total+=purchase[i];
        }
        System.out.println("Total Amount spend is : ₹"+total);
        System.out.println("Your Average spending per purchase is : ₹"+ total/purchase.length);
        sc.close();
    }
}
