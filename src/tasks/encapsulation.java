package tasks;

import java.util.Scanner;

class Student_ {
    private String name;
    private double cgpa;
    private int roll_no;
    private String dept;
    boolean valid = true;
    void Setter(String name,int roll_no,String dept,double cgpa){
        this.name = name;
        this.roll_no = roll_no;
        this.dept = dept;
        if(cgpa>=0 && cgpa<=10){
            this.cgpa = cgpa;
        }
        else{
            valid = false;
            System.out.println("Invalid value");
        }
    }
    void getter(){
        System.out.println("==================");
        System.out.println("Student Details");
        System.out.println("==================");
        System.out.println("Name: "+name);
        System.out.println("Roll No: "+roll_no);
        System.out.println("Department: "+dept);
        System.out.println("CGPA: "+cgpa);
    }
}
public class encapsulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student_ s = new Student_();
        System.out.println("Enter Student Name : ");
        String name = sc.next();
        System.out.println("Enter Student roll no : ");
        int roll_no = sc.nextInt();
        System.out.println("Enter Student dept : ");
        String dept = sc.next();
        System.out.println("Enter Student cgpa : ");
        double cgpa = sc.nextDouble();
        s.Setter(name,roll_no,dept,cgpa);
        s.getter();
    }
}
