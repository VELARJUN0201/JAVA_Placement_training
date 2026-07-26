package projects;
import java.util.Scanner;

class QuizApplication {

    Scanner sc ;

    QuizApplication(Scanner sc) {
        this.sc = sc;
    }

    String username = "admin";
    String password = "1234";

    String[] categories = {
            "Aptitude",
            "Programming",
            "Logical Reasoning",
            "Verbal",
            "General Knowledge"
    };

    int[] marks = new int[5];
    boolean[] played = new boolean[5];

    void aptitudeQuiz() {

        if (played[0]) {
            System.out.println("You already completed this quiz.");
            return;
        }

        int score = 0;

        System.out.println("\nAPTITUDE QUIZ");

        System.out.println("1. 10 + 20 = ?");
        System.out.println("1)20 2)25 3)30 4)40");
        if (sc.nextInt() == 3)
            score++;

        System.out.println("2. 15 x 2 = ?");
        System.out.println("1)20 2)30 3)40 4)15");
        if (sc.nextInt() == 2)
            score++;

        System.out.println("3. Square root of 81?");
        System.out.println("1)8 2)9 3)7 4)6");
        if (sc.nextInt() == 2)
            score++;

        System.out.println("4. 100 / 10 = ?");
        System.out.println("1)5 2)20 3)10 4)15");
        if (sc.nextInt() == 3)
            score++;

        System.out.println("5. 25 + 25 = ?");
        System.out.println("1)45 2)50 3)55 4)60");
        if (sc.nextInt() == 2)
            score++;

        marks[0] = score;
        played[0] = true;

        System.out.println("Score : " + score + "/5");
    }

    void programmingQuiz() {

        if (played[1]) {
            System.out.println("You already completed this quiz.");
            return;
        }

        int score = 0;

        System.out.println("\nPROGRAMMING QUIZ");

        System.out.println("1. Java is?");
        System.out.println("1)Language 2)Database 3)Browser 4)OS");
        if (sc.nextInt() == 1)
            score++;

        System.out.println("2. Which keyword creates object?");
        System.out.println("1)this 2)new 3)class 4)void");
        if (sc.nextInt() == 2)
            score++;

        System.out.println("3. JVM stands for?");
        System.out.println("1)Java Virtual Machine 2)Java Variable Method 3)Joint VM 4)None");
        if (sc.nextInt() == 1)
            score++;

        System.out.println("4. Which loop executes at least once?");
        System.out.println("1)for 2)while 3)do while 4)foreach");
        if (sc.nextInt() == 3)
            score++;

        System.out.println("5. Scanner belongs to?");
        System.out.println("1)java.io 2)java.util 3)java.lang 4)java.sql");
        if (sc.nextInt() == 2)
            score++;

        marks[1] = score;
        played[1] = true;

        System.out.println("Score : " + score + "/5");
    }

    void logicalQuiz() {

        if (played[2]) {
            System.out.println("Already Played.");
            return;
        }

        int score = 0;

        System.out.println("\nLOGICAL REASONING");

        System.out.println("1. Odd one out?");
        System.out.println("1)Apple 2)Banana 3)Car 4)Orange");
        if (sc.nextInt() == 3)
            score++;

        System.out.println("2. Next: 2,4,6,8,?");
        System.out.println("1)10 2)12 3)9 4)7");
        if (sc.nextInt() == 1)
            score++;

        System.out.println("3. Opposite of Hot?");
        System.out.println("1)Cold 2)Big 3)Fast 4)Near");
        if (sc.nextInt() == 1)
            score++;

        System.out.println("4. Which is a bird?");
        System.out.println("1)Dog 2)Crow 3)Lion 4)Tiger");
        if (sc.nextInt() == 2)
            score++;

        System.out.println("5. Which is largest?");
        System.out.println("1)Ant 2)Elephant 3)Rat 4)Cat");
        if (sc.nextInt() == 2)
            score++;

        marks[2] = score;
        played[2] = true;

        System.out.println("Score : " + score + "/5");
    }

    void verbalQuiz() {

        if (played[3]) {
            System.out.println("Already Played.");
            return;
        }

        int score = 0;

        System.out.println("\nVERBAL");

        System.out.println("1. Synonym of Happy?");
        System.out.println("1)Sad 2)Joyful 3)Angry 4)Lazy");
        if (sc.nextInt() == 2)
            score++;

        System.out.println("2. Antonym of Begin?");
        System.out.println("1)Start 2)Open 3)End 4)First");
        if (sc.nextInt() == 3)
            score++;

        System.out.println("3. Correct spelling?");
        System.out.println("1)Recieve 2)Receive 3)Receeve 4)Receve");
        if (sc.nextInt() == 2)
            score++;

        System.out.println("4. Choose noun.");
        System.out.println("1)Run 2)Quickly 3)Book 4)Fast");
        if (sc.nextInt() == 3)
            score++;

        System.out.println("5. Plural of Child?");
        System.out.println("1)Childs 2)Children 3)Childes 4)Child");
        if (sc.nextInt() == 2)
            score++;

        marks[3] = score;
        played[3] = true;

        System.out.println("Score : " + score + "/5");
    }

    void gkQuiz() {

        if (played[4]) {
            System.out.println("Already Played.");
            return;
        }

        int score = 0;

        System.out.println("\nGENERAL KNOWLEDGE");

        System.out.println("1. Capital of India?");
        System.out.println("1)Mumbai 2)Delhi 3)Chennai 4)Kolkata");
        if (sc.nextInt() == 2)
            score++;

        System.out.println("2. National Animal?");
        System.out.println("1)Lion 2)Tiger 3)Elephant 4)Horse");
        if (sc.nextInt() == 2)
            score++;

        System.out.println("3. Earth is?");
        System.out.println("1)Planet 2)Star 3)Moon 4)Galaxy");
        if (sc.nextInt() == 1)
            score++;

        System.out.println("4. Largest Ocean?");
        System.out.println("1)Indian 2)Pacific 3)Atlantic 4)Arctic");
        if (sc.nextInt() == 2)
            score++;

        System.out.println("5. 2024 Olympics held in?");
        System.out.println("1)Tokyo 2)Paris 3)London 4)Delhi");
        if (sc.nextInt() == 2)
            score++;

        marks[4] = score;
        played[4] = true;

        System.out.println("Score : " + score + "/5");
    }

    void showMarks() {

        System.out.println("\n========= MARK LIST =========");

        int total = 0;

        for (int i = 0; i < categories.length; i++) {

            System.out.print(categories[i] + " : ");

            if (played[i]) {
                System.out.println(marks[i] + "/5");
                total += marks[i];
            } else {
                System.out.println("Not Played");
            }
        }

        System.out.println("--------------------------");
        System.out.println("Total Marks : " + total + "/25");
    }

}

public class Quiz_Application{

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            QuizApplication quiz = new QuizApplication(sc);

            System.out.println("=========== QUIZ APPLICATION ===========");

            System.out.print("Enter Username : ");
            String user = sc.nextLine();

            System.out.print("Enter Password : ");
            String pass = sc.nextLine();

            if (user.equals("admin") && pass.equals("1234")) {

                System.out.println("\nLogin Successful!");

                int choice;

                do {

                    System.out.println("\n========= MAIN MENU =========");
                    System.out.println("1. Aptitude");
                    System.out.println("2. Programming");
                    System.out.println("3. Logical Reasoning");
                    System.out.println("4. Verbal");
                    System.out.println("5. General Knowledge");
                    System.out.println("6. View Marks");
                    System.out.println("7. Exit");

                    System.out.print("Enter Choice : ");
                    choice = sc.nextInt();

                    switch (choice) {

                        case 1:
                            quiz.aptitudeQuiz();
                            break;

                        case 2:
                            quiz.programmingQuiz();
                            break;

                        case 3:
                            quiz.logicalQuiz();
                            break;

                        case 4:
                            quiz.verbalQuiz();
                            break;

                        case 5:
                            quiz.gkQuiz();
                            break;

                        case 6:
                            quiz.showMarks();
                            break;

                        case 7:
                            System.out.println("Thank You!");
                            break;

                        default:
                            System.out.println("Invalid Choice!");

                    }

                } while (choice != 7);

            } else {

                System.out.println("Invalid Username or Password.");

            }

            sc.close();
        }
    }

