package java11.Basics._9_7_26_;
import java.util.Scanner;
import java.util.Random;
public class task5_dice {
    public static void main(String[] args){
        Random r= new Random();
        Scanner sc = new Scanner(System.in);
        int dice ;
        int choice ;dice = r.nextInt(6)+1;
        do{
            System.out.print("Enter your choice : ");
            choice = sc.nextInt();

            if(choice==dice){

                System.out.println("The Value Dice Rolled Is : "+dice+"\n YOU WIN\n");
                break;
            }
            else if(choice!=dice && choice>=1 && choice<=6){
                System.out.println("You Lose.");
            }
            else{
                System.out.println("invalid choice , try again\n\n");
            }

        }while(true);
    }
}
