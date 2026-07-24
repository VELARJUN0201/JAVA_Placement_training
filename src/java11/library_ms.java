package java11;

import java.util.Scanner;

class Library {
    String[] books = {
            "Java Programming",
            "Python java.Basics",
            "Data Structures",
            "Operating Systems",
            "Computer Networks"
    };

    boolean[] issued = new boolean[5];

    Library() {
        for (int i = 0; i < issued.length; i++) {
            issued[i] = false;
        }
    }

    void displayBooks() {
        System.out.println("\n----- Book List -----");
        for (int i = 0; i < books.length; i++) {
            if (issued[i])
                System.out.println((i + 1) + ". " + books[i] + " (Issued)");
            else
                System.out.println((i + 1) + ". " + books[i] + " (Available)");
        }
    }

    void issueBook(int bookNo) {
        if (bookNo >= 1 && bookNo <= books.length) {
            if (!issued[bookNo - 1]) {
                issued[bookNo - 1] = true;
                System.out.println("Book Issued Successfully.");
            } else {
                System.out.println("Book is already issued.");
            }
        } else {
            System.out.println("Invalid Book Number.");
        }
    }

    void returnBook(int bookNo) {
        if (bookNo >= 1 && bookNo <= books.length) {
            if (issued[bookNo - 1]) {
                issued[bookNo - 1] = false;
                System.out.println("Book Returned Successfully.");
            } else {
                System.out.println("This book was not issued.");
            }
        } else {
            System.out.println("Invalid Book Number.");
        }
    }
}

public class library_ms {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library lib = new Library();

        String username, password;

        System.out.println("===== java.Library Management System =====");

        System.out.print("Enter Username: ");
        username = sc.next();

        System.out.print("Enter Password: ");
        password = sc.next();

        if (username.equals("admin") && password.equals("1234")) {

            System.out.println("\nLogin Successful!");

            int choice;

            do {
                System.out.println("\n===== MENU =====");
                System.out.println("1. Display Books");
                System.out.println("2. Issue Book");
                System.out.println("3. Return Book");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        lib.displayBooks();
                        break;

                    case 2:
                        lib.displayBooks();
                        System.out.print("Enter Book Number to Issue: ");
                        int issue = sc.nextInt();
                        lib.issueBook(issue);
                        break;

                    case 3:
                        lib.displayBooks();
                        System.out.print("Enter Book Number to Return: ");
                        int ret = sc.nextInt();
                        lib.returnBook(ret);
                        break;

                    case 4:
                        System.out.println("Thank You! Visit Again.");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 4);

        } else {
            System.out.println("Invalid Username or Password.");
        }

        sc.close();
    }
}
