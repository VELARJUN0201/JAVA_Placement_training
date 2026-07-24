package java11.Basics.basic_1;

import java.util.Scanner;

public class id_card {
    public static void main (String[] args){
        long reg,phone;
        int batch;
        String name,branch,father_name,dob,bg,address;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Name : ");
        name=sc.nextLine();
        System.out.print("Enter your Register number : ");
        reg=sc.nextLong();
        System.out.print("Enter your Batch : ");
        batch=sc.nextInt();
        sc.nextLine();
        System.out.print("Enter your FatherName : ");
        father_name=sc.nextLine();
        System.out.print("Enter your Date of Birth : ");
        dob=sc.nextLine();
        System.out.print("Enter your blood group : ");bg=sc.nextLine();
        System.out.print("Enter your Address: ");
        address=sc.nextLine();
        System.out.print("Enter your Phone no : ");
        phone = sc.nextLong();

        System.out.print("\n-------------------------------------------- ");
        System.out.print("\n             IDENTICARD INFO");
        System.out.print("\n-------------------------------------------- ");

        System.out.print("\n NAME : "+ name);
        System.out.print("\n REGISTER NUMBER : "+ reg);
        System.out.print("\n BATCH : "+ batch);
        System.out.print("\n FATHER NAME : "+ father_name);
        System.out.print("\n DOB : "+ dob);
        System.out.print("\n BLOOD GROUP : "+ bg);
        System.out.print("\n ADDRESS : "+ address);
        System.out.print("\n PHONE NUMBER : "+ phone);
        sc.close();


    }
}
