/*
 * The Fibonacci algorithm (Algorithms: "Example: Fibonacci", Study Questions 9 and 10).
 * n = 8 -> 0 1 1 2 3 5 8 13; n = 5 -> 0 1 1 2 3 (a, b and next at the end of each round).
 * Question 9: if the last two assignments swap places, n = 6 prints 0 1 2 4 8 16.
 */
public class Fibonacci {

    // read n / a = 0, b = 1 / from 0 to n-1: print a, next = a + b, a = b, b = next
    static void fibonacci(int n) {
        int a = 0, b = 1;
        for (int round = 0; round < n; round++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;          // first a = b ...
            b = next;       // ... then b = next
        }
        System.out.println();
    }

    // Question 10: a, b and next at the end of every round
    static void trace(int n) {
        int a = 0, b = 1;
        for (int round = 0; round < n; round++) {
            int printed = a;
            int next = a + b;
            a = b;
            b = next;
            System.out.println("Round " + round + ": printed = " + printed + ", next = " + next
                    + ", a = " + a + ", b = " + b);
        }
    }

    // Question 9: the order of the assignments is changed (wrong)
    static void wrongOrder(int n) {
        int a = 0, b = 1;
        for (int round = 0; round < n; round++) {
            System.out.print(a + " ");
            int next = a + b;
            b = next;       // swapped places
            a = b;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        fibonacci(8);     // 0 1 1 2 3 5 8 13
        trace(5);         // printed 0 1 1 2 3; final state a = 5, b = 8
        wrongOrder(6);    // 0 1 2 4 8 16 (correct: 0 1 1 2 3 5)
    }
}

/* Expected output:
0 1 1 2 3 5 8 13
Round 0: printed = 0, next = 1, a = 1, b = 1
Round 1: printed = 1, next = 2, a = 1, b = 2
Round 2: printed = 1, next = 3, a = 2, b = 3
Round 3: printed = 2, next = 5, a = 3, b = 5
Round 4: printed = 3, next = 8, a = 5, b = 8
0 1 2 4 8 16
*/
