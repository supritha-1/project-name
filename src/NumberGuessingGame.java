
import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {
    public static void main(String56[] args){
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int NumberToGuess = rand.nextInt(100)+1;
        int userguess = 0;
        int attempts = 0;
         System.out.println("Welcome to the number guessing game");
         System.out.println("I have choosen the number 1 to 100.Try to guess it !");
           
         while (userguess != NumberToGuess) {
            System.out.println("Enter your guess: ");
            userguess = sc.nextInt();
            attempts++;

            if (userguess < NumberToGuess) {
                System.out.println("Too low! try again");
            }
            else if (userguess > NumberToGuess) {
                System.out.println("Too high! try again");
            }
            else {
                System.out.println("correct you guessed it in"  +attempts+ "tries");
            }

         }
         sc.close();


    }
}