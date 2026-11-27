/*
 * Number guessing game: a while loop until the target is found (Slide 39).
 * The fixed seed new Random(42) makes the target 31; the guesses are read from a string instead of the keyboard.
 * Expected output: 50 Lower, 25 Higher, 37 Lower, 31 -> "Got it in 4 tries"
 */
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Random rnd = new Random(42);                   // on the slide: new Random()
        Scanner in = new Scanner("50 25 37 31");       // on the slide: new Scanner(System.in)
        int target = rnd.nextInt(100) + 1;  // 1..100
        int guess = 0, tries = 0;
        while (guess != target) {
            guess = in.nextInt();
            tries++;
            System.out.print("Guess " + guess + ": ");
            if (guess < target) System.out.println("Higher");
            if (guess > target) System.out.println("Lower");
        }
        System.out.println("Correct!");
        System.out.println("Got it in " + tries + " tries");
        in.close();
    }
}

/* Expected output:
Guess 50: Lower
Guess 25: Higher
Guess 37: Lower
Guess 31: Correct!
Got it in 4 tries
*/
