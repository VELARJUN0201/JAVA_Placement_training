package java11;

import java.util.Scanner;
public class Student_result_analyser {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the name of the student : ");
        String name = sc.nextLine();
        int[] marks = new int[5];
        String[] grades = new String[5];
        String[] porf = new String[5];
        String[] Subjects = {"English","Tamil","Maths","Science","Social"};
        int tot = 0;
        int high = 0;
        int low = 0;
        for (int i = 0; i < marks.length; i++) {
            System.out.print("enter marks for " + Subjects[i] + " : ");
            marks[i] = sc.nextInt();
            tot += marks[i];

            if(marks[i]>=90){
                grades[i] = "O";
            }
            else if(marks[i]>=80){
                grades[i] = "A";
            }
            else if(marks[i]>=70){
                grades[i] = "B";
            }
            else if(marks[i]>=60){
                grades[i] = "C";
            }
            else if(marks[i]>=50){
                grades[i] = "D";
            }
            else {
                grades[i] = "F";
            }
            if(grades[i].equals("F")){
               porf[i] = "Fail";
            }
            else{
                porf[i] = "Pass";
            }
        }
        double avg= (double) tot / 5;
        System.out.println("\n\nStudent Name : " + name);
        System.out.println("Result Summary :");
        System.out.println("==========================================================");
        System.out.println("S.no\t\tSubject\t\tMark\t\tGrade\t\tPass/fail");
        System.out.println("==========================================================");
        for(int i=0;i<marks.length;i++){
            System.out.println((i+1)+" )\t\t\t"+Subjects[i]+"\t\t\t"+marks[i]+"\t\t\t"+grades[i]+"\t\t\t"+porf[i]);
        }
        high=marks[0];
        low=marks[0];
        for(int i=0;i< marks.length;i++){
            if (marks[i] > high) {
                high = marks[i];
            }
            if (marks[i] < low) {
                low = marks[i];
            }
        }
        System.out.println("==========================================================");
        System.out.println("Total Marks :"+tot+"/500");
        System.out.println("Average Mark :"+avg);
        System.out.println("Highest Mark :"+high);
        System.out.println("Lowest Mark :"+low);
    }
}
