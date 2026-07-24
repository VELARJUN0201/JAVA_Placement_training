package tasks;

import java.util.Scanner;

class clc{
    void add(int a,int b){
        System.out.println("add 1 :"+(a+b));
    }
    void add(double a,double b){
        System.out.println("add 2 :"+(a+b));
    }
    void add(int a,int b,int c){
        System.out.println("add 3 :"+(a+b+c));
    }
}
public class poly1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        clc obj = new clc();
        obj.add(10,20);
        obj.add(20.5,30.7);
        obj.add(20,30,78);
    }
}
