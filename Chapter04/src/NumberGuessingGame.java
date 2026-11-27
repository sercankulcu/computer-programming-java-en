/*
 * Number guessing game (Flowcharts: "Number Guessing Game Step by Step"; Study Question 30).
 * secret = 37; the guesses are read from a fixed string. 50, 25, 37 -> Lower, Higher, Got it (3rd try);
 * 20, 40, 37 -> Higher, Lower, Got it (3rd try). Exercise: a rule of at most 5 tries.
 */
import java.util.Scanner;

public class NumberGuessingGame {

    static void play(String inputs) {
        Scanner in = new Scanner(inputs);
        int secret = 37, tries = 0;   // normally chosen at random
        while (true) {
            int guess = in.nextInt();
            tries = tries + 1;
            if (guess == secret) {
                System.out.println("Got it (try " + tries + ")");
                break;
            }
            if (guess < secret)
                System.out.println("Higher");
            else
                System.out.println("Lower");
        }
    }

    // Exercise: "You lose" if the number is not guessed in 5 tries
    static void fiveTries(String inputs) {
        Scanner in = new Scanner(inputs);
        int secret = 37, tries = 0;
        while (tries < 5) {
            int guess = in.nextInt();
            tries = tries + 1;
            if (guess == secret) {
                System.out.println("Got it (try " + tries + ")");
                return;
            }
            System.out.println(guess < secret ? "Higher" : "Lower");
        }
        System.out.println("You lose");
    }

    public static void main(String[] args) {
        play("50 25 37");
        System.out.println("---");
        play("20 40 37");
        System.out.println("---");
        fiveTries("10 90 30 40 35");
    }
}

/* Expected output:
Lower
Higher
Got it (try 3)
---
Higher
Lower
Got it (try 3)
---
Higher
Lower
Higher
Lower
Higher
You lose
*/
