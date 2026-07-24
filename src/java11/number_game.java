package java11;

import java.util.Random;
import java.util.Scanner;
public class number_game {
    public static  void main(String[] args){
        Random r = new Random();
        Scanner sc = new Scanner(System.in);
        int tar = r.nextInt(100)+1;
        int guess;
        System.out.println("Guess A Number between 1-100 :");
        do{
            System.out.println("Enter Your Guess : ");
            guess = sc.nextInt();
            if(guess<=100 && guess>=1) {
                if (guess > tar) {
                    System.out.println("Your Guess is too High.");
                } else if (guess < tar) {
                    System.out.println("Your Guess is too Low");
                }
                else{
                    System.out.println("Congragulation,Your guess is Correct.");
                }

            }
            else{
                System.out.println("invalid input ,Please enter an value between 1-100");
            }
        }while(tar!=guess);
    }
}
