package tasks;
import java.io.*;
import java.util.Scanner;

public class filestudent {

    static final String FILE_NAME = "students.txt";

    // Add student record
    public static void addStudent() {
        Scanner sc = new Scanner(System.in);

        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            System.out.print("Enter Roll No: ");
            int roll = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            out.println(roll + "," + name + "," + course);

            System.out.println("Student record saved successfully.");

        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }
    }

    // Display student records
    public static void displayStudents() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No records found.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            System.out.println("\n-----------------------------------------");
            System.out.printf("%-10s %-20s %-15s%n", "Roll No", "Name", "Course");
            System.out.println("-----------------------------------------");

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 3) {
                    System.out.printf("%-10s %-20s %-15s%n",
                            data[0], data[1], data[2]);
                }
            }

            System.out.println("-----------------------------------------");

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Student Record System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    System.out.println("Program Ended.");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}