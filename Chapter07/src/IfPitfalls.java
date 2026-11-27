/*
 * Common if pitfalls (Practice Questions 1-6): braces, the boundary value (> and >=),
 * a semicolon after if, and an if without braces where only the first statement depends on the condition.
 * Expected output: B | A | not greater, at least 5 | Positive, Done | B, C
 */
public class IfPitfalls {

    public static void main(String[] args) {
        // Question 1
        int x = 3;
        if (x > 5)
            System.out.println("A");
        else
            System.out.println("B");            // B

        // Question 2: the letters printed by the branches are swapped
        if (x > 5) {
            System.out.println("B");
        } else {
            System.out.println("A");            // A
        }

        // Question 3: boundary value
        x = 5;
        if (x > 5)
            System.out.println("greater");
        else
            System.out.println("not greater");  // not greater
        if (x >= 5)
            System.out.println("at least 5");   // at least 5

        // Question 5: if (x > 0); -> empty statement, println always runs
        x = -3;
        if (x > 0);
            System.out.println("Positive");     // printed anyway!
        System.out.println("Done");

        // Question 6: no braces -> only the first statement depends on the condition
        x = 2;
        if (x > 5)
            System.out.println("A");
            System.out.println("B");            // the indentation is misleading: always runs
        System.out.println("C");
    }
}

/* Expected output:
B
A
not greater
at least 5
Positive
Done
B
C
*/
