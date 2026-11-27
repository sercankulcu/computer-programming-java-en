/*
 * The if-else statement: the first block runs if the condition is true, the else block if it is false (Slides 7-8).
 * Read from a fixed string instead of the keyboard: scores 75 and 45.
 * Expected output: 75 -> Pass, 45 -> Fail
 */
import java.util.Scanner;

public class IfElse {

    public static void main(String[] args) {
        Scanner in = new Scanner("75 45");   // instead of new Scanner(System.in)

        for (int round = 0; round < 2; round++) {
            int score = in.nextInt();
            System.out.print(score + " -> ");
            if (score >= 60) {
                System.out.println("Pass");
            } else {
                System.out.println("Fail");
            }
        }
        in.close();
    }
}

/* Expected output:
75 -> Pass
45 -> Fail
*/
