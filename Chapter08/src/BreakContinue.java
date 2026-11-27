/*
 * break ends the loop, continue skips the rest of the round (Slides 13-14, Practice Question 18).
 * Expected output: "1 2 4 5 7 | done" and "1 2 3 5 6 7 9 | end"
 */
public class BreakContinue {

    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            if (i % 3 == 0) continue;
            if (i == 8) break;
            System.out.print(i + " ");
        }
        System.out.println("| done");

        // Question 18
        for (int i = 1; i <= 12; i++) {
            if (i % 4 == 0) continue;
            if (i == 10) break;
            System.out.print(i + " ");
        }
        System.out.println("| end");
    }
}

/* Expected output:
1 2 4 5 7 | done
1 2 3 5 6 7 9 | end
*/
