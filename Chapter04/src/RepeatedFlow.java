/*
 * Repeated flow: a returning arrow = a loop (Flowcharts: "Repeated Flow", "do-while Flowchart";
 * Study Questions 14, 15, 16, 28). Expected: 1 2 3 4 5; 1 4 7 10 (i = 13 at exit); 25; 012;
 * a counter that is not incremented is cut short; do-while input validation (7, 0, 3) -> Invalid, Invalid, 3.
 */
import java.util.Scanner;

public class RepeatedFlow {
    public static void main(String[] args) {
        // i = 1; while i <= 5: print i, i = i + 1
        int i = 1;
        while (i <= 5) {
            System.out.print(i + " ");
            i = i + 1;
        }
        System.out.println();

        // Question 14: a counter that goes up by three
        i = 1;
        int decisions = 0;
        while (true) {
            decisions++;
            if (!(i <= 10)) break;
            System.out.print(i + " ");
            i = i + 3;
        }
        System.out.println("(decision " + decisions + " times, i = " + i + " at exit)");

        // Question 16: the accumulator starts at 10; the print is outside the loop
        int x = 10;
        for (i = 1; i <= 5; i++) {
            x = x + i;
        }
        System.out.println(x);   // 25

        // Question 28: print puts no space
        i = 0;
        while (i < 3) {
            System.out.print(i);
            i++;
        }
        System.out.println();    // 012

        // Question 15: if the counter is not incremented the loop never ends (limited to 5 rounds here)
        i = 1;
        int guard = 0;
        while (i <= 10) {
            System.out.print(i + " ");
            // i = i + 1;  missing! i stays 1
            guard++;
            if (guard == 5) {
                System.out.println("... (infinite loop, cut after 5 rounds)");
                break;
            }
        }

        // do-while: body first (read), the condition at the end; inputs 7, 0, 3
        Scanner in = new Scanner("7 0 3");
        int number;
        do {
            number = in.nextInt();
            if (number < 1 || number > 5)
                System.out.println(number + ": Invalid");
        } while (number < 1 || number > 5);
        System.out.println(number);   // 3
    }
}

/* Expected output:
1 2 3 4 5
1 4 7 10 (decision 5 times, i = 13 at exit)
25
012
1 1 1 1 1 ... (infinite loop, cut after 5 rounds)
7: Invalid
0: Invalid
3
*/
