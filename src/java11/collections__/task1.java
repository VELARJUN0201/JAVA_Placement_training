package java11.collections__;
import java.util.*;
public class task1 {
    public static void main(String[] args) {
        ArrayList<String> Students=new ArrayList<>();
        Students.add("Arjun");
        Students.add("Arun");
        Students.add("Aarav");
        Students.add("Akash");
        Students.add("Anbu");
        for(int i = 0;i<Students.size();i++){
            System.out.print(Students.get(i)+" ");
        }
        Students.set(2,"Aadil");
        System.out.println();
        for(int i = 0;i<Students.size();i++){
            System.out.print(Students.get(i)+" ");
        }
        Students.remove(1);
        System.out.println();
        for(int i = 0;i<Students.size();i++){
            System.out.print(Students.get(i)+" ");
        }
        System.out.println();

        System.out.println("IS Akash Included : "+Students.contains("Akash"));
        System.out.println("Total Students is  : "+Students.size());
        ArrayList<String> Students2=new ArrayList<>();
        System.out.println("is Student List Empty : "+Students.isEmpty());
        System.out.println("is Student2 List Empty : "+Students2.isEmpty());

    }
}
