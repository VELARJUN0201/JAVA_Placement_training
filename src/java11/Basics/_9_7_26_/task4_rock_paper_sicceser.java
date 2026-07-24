package java11.Basics._9_7_26_;
import java.util.*;
public class task4_rock_paper_sicceser {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int play = 1;

        while (play == 1) {

            System.out.println("Rock Paper Scissors");
            System.out.println("1. Rock");
            System.out.println("2. Paper");
            System.out.println("3. Scissors");

            System.out.print("Enter your choice: ");
            int user = sc.nextInt();

            int computer = random.nextInt(3) + 1;

            System.out.print("Computer chose: ");

            if (computer == 1)
                System.out.println("Rock");
            else if (computer == 2)
                System.out.println("Paper");
            else
                System.out.println("Scissors");

            if (user == computer) {
                System.out.println("Match Draw!");
            }
            else if ((user == 1 && computer == 3) ||
                    (user == 2 && computer == 1) ||
                    (user == 3 && computer == 2)) {
                System.out.println("You Win!");
            }
            else {
                System.out.println("Computer Wins!");
            }

            System.out.print("\nPlay Again? (1 = Yes, 0 = No): ");
            play = sc.nextInt();
            System.out.println();
        }

        sc.close();
    }
}
