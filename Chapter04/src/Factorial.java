/*
 * The factorial algorithm (Algorithms: "Example: Factorial", trace table, test cases).
 * n = 5 -> 120, n = 0 -> 1, n = -3 -> error, n = 21 -> constraint warning (21! does not fit in a long).
 * Study Questions 5 (result starts at 0 gives 0) and 6 (i < n boundary error: n = 5 -> 24) are shown as well.
 */
public class Factorial {

    // The algorithm from the lecture; constraint 0 <= n <= 20 (Exercise: warning for n = 21)
    static void factorial(int n) {
        if (n < 0) {
            System.out.println("n = " + n + " -> error");
            return;
        }
        if (n > 20) {
            System.out.println("n = " + n + " -> warning: constraint 0 <= n <= 20 (" + n + "! does not fit in a long)");
            return;
        }
        long result = 1;
        int i = 2;
        while (i <= n) {
            result = result * i;
            i = i + 1;
        }
        System.out.println("n = " + n + " -> " + result);
    }

    // Trace table: i is the value at the start of the round, result the value at the end
    static void trace(int n) {
        long result = 1;
        int i = 2;
        System.out.println("moment\t\ti\tresult\ti <= n");
        System.out.println("start\t\t" + i + "\t" + result + "\t-");
        int round = 1;
        while (i <= n) {
            int startI = i;
            result = result * i;
            i = i + 1;
            System.out.println("round " + round + "\t\t" + startI + "\t" + result + "\ttrue");
            round++;
        }
        System.out.println("exit\t\t" + i + "\t" + result + "\t" + i + " <= " + n + " false");
    }

    public static void main(String[] args) {
        factorial(5);    // 120 (normal)
        factorial(0);    // 1 (boundary: the loop never runs)
        factorial(1);    // 1
        factorial(-3);   // error (invalid)
        factorial(20);   // 2432902008176640000 (fits in a long)
        factorial(21);   // warning (too large)

        System.out.println();
        trace(4);        // trace table for n = 4

        // If the constraint is not checked, a long silently overflows for 21!
        long overflowed = 1;
        for (int i = 2; i <= 21; i++) overflowed = overflowed * i;
        System.out.println("\n21! with long: " + overflowed + " (correct 51090942171709440000)");

        // Question 5: if result starts at 0
        int result = 0;
        int i = 2;
        while (i <= 5) {
            result = result * i;
            i = i + 1;
        }
        System.out.println("Question 5 (result = 0, n = 5): " + result);   // 0

        // Question 6: if the condition is written i < n
        int[] inputs = {5, 1};
        for (int n : inputs) {
            result = 1;
            i = 2;
            while (i < n) {
                result = result * i;
                i = i + 1;
            }
            System.out.println("Question 6 (i < n, n = " + n + "): " + result);   // 24, 1
        }
    }
}

/* Expected output:
n = 5 -> 120
n = 0 -> 1
n = 1 -> 1
n = -3 -> error
n = 20 -> 2432902008176640000
n = 21 -> warning: constraint 0 <= n <= 20 (21! does not fit in a long)

moment		i	result	i <= n
start		2	1	-
round 1		2	2	true
round 2		3	6	true
round 3		4	24	true
exit		5	24	5 <= 4 false

21! with long: -4249290049419214848 (correct 51090942171709440000)
Question 5 (result = 0, n = 5): 0
Question 6 (i < n, n = 5): 24
Question 6 (i < n, n = 1): 1
*/
