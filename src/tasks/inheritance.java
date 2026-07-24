package tasks;

import java.util.Scanner;

class employeee_new{
    int id;
    String name;
    double salary;
    void Display(){
        System.out.println("Employee ID is : " + id);
        System.out.println("Employee Name is : " + name);
        System.out.println("Employee Salary is : " + salary);
    }
}

class manager extends employeee_new{
    String department;
    void Show_dept(){
        System.out.println("Manager Department Name is : " + department);
    }
}
class developer extends employeee_new{
    String language;
    void Show_language(){
        System.out.println("Developer Language is : " + language);
    }
}
public class inheritance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        employeee_new emp = new employeee_new();
        System.out.println("Enter Employee ID");
        emp.id = sc.nextInt();
        System.out.println("Enter Employee Name");
        emp.name = sc.next();
        System.out.println("Enter Employee Salary");
        emp.salary = sc.nextDouble();
        emp.Display();
        manager m = new manager();
        System.out.println("Enter Manager Id : ");
        m.id = sc.nextInt();
        System.out.println("Enter Manager Name : ");
        m.name = sc.next();
        System.out.println("Enter Manager Salary : ");
        m.salary = sc.nextDouble();
        System.out.println("Enter Manager Department : ");
        m.department = sc.next();
        m.Display();
        m.Show_dept();
        developer d = new developer();
        System.out.println("Enter Developer Id : ");
        d.id = sc.nextInt();
        System.out.println("Enter Developer Name : ");
        d.name = sc.next();
        System.out.println("Enter Developer Salary : ");
        d.salary = sc.nextDouble();
        System.out.println("Enter Developer language : ");
        d.language = sc.next();
        d.Display();
        d.Show_language();
        sc.close();
    }
}
