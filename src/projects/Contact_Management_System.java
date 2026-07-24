package projects;
import java.util.Scanner;
import java.util.ArrayList;
public class Contact_Management_System {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> Contact = new ArrayList<>();
        int choice;
        do {
            System.out.println("1. Add Contact");
            System.out.println("2. Search Contacts");
            System.out.println("3. Delete Contact");
            System.out.println("4. Display Contact");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter Contact Name:");
                    String name = sc.next();
                    Contact.add(name);
                    System.out.println("Contact Added Successfully");
                    break;
                case 2:
                    System.out.println("Enter Contact name:");
                    String Search = sc.next();
                    if (Contact.contains(Search)) {
                        System.out.println("Contact found Successfully");
                    } else {
                        System.out.println("Contact not found ");
                    }
                    break;
                case 3:
                    System.out.println("Enter Contact name:");
                    String remove = sc.next();
                    Contact.remove(remove);
                    System.out.println("Contact Removed Successfully");
                    break;
                case 4:
                    System.out.println("Contact list : ");
                    for (String contact : Contact) {
                        System.out.println(contact);
                    }
                    break;
                case 5:
                    System.out.println("Thank you");
                    System.out.println("Exit");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 5);
        sc.close();
    }
}



