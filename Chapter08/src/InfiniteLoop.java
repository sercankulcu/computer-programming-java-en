/*
 * Infinite loop: if the condition never becomes false the loop never ends (Slide 17, Practice Questions 34-35).
 * Instead of running a real infinite loop, it is shown with a round limit (SAFETY_LIMIT).
 * Expected output: when i++ is forgotten i stays 1; in the fixed version 5! = 120
 */
public class InfiniteLoop {

    static final int SAFETY_LIMIT = 5;   // a real program has no such limit

    // Question 34: i++ was forgotten -> while (i <= n) is always true
    static long buggyFactorial(int n) {
        long result = 1;
        int i = 1;
        int round = 0;
        while (i <= n) {
            result *= i;
            // i++;  forgotten
            round++;
            System.out.println("round " + round + ": i = " + i + ", result = " + result);
            if (round == SAFETY_LIMIT) {
                System.out.println("... i does not change, the loop would run forever");
                break;
            }
        }
        return result;
    }

    // Question 35: the correct version
    static long computeFactorial(int n) {
        long result = 1;
        int i = 1;
        while (i <= n) {
            result *= i;
            i++;
        }
        return result;
    }

    public static void main(String[] args) {
        buggyFactorial(5);
        System.out.println("Fixed: " + computeFactorial(5));   // 120

        // Updating in the wrong direction: with i-- the condition i <= 10 holds for a very long time (until int wraps)
        int round = 0;
        for (int i = 0; i <= 10; i--) {
            round++;
            if (round == SAFETY_LIMIT) {
                System.out.println("with i--, i = " + i + ", the condition is still true");
                break;
            }
        }
    }
}

/* Expected output:
round 1: i = 1, result = 1
round 2: i = 1, result = 1
round 3: i = 1, result = 1
round 4: i = 1, result = 1
round 5: i = 1, result = 1
... i does not change, the loop would run forever
Fixed: 120
with i--, i = -4, the condition is still true
*/
