/*
 * The dangling else: an else attaches to the nearest unmatched if, regardless of indentation
 * (Slides 15-16, Practice Questions 14-15). Braces make the intent clear.
 * Expected output: 0, 2, 2, 9
 */
public class DanglingElse {

    public static void main(String[] args) {
        // Slide 15: the else belongs to the inner if (b > 0); since a <= 0 nothing happens
        int a = -1, b = 5, x = 0;
        if (a > 0)
            if (b > 0)
                x = 1;
            else
                x = 2;
        System.out.println(x);   // 0

        // Slide 16: the fix - the else attaches to the outer if
        a = -1; b = 5; x = 0;
        if (a > 0) {
            if (b > 0) x = 1;
        } else {
            x = 2;
        }
        System.out.println(x);   // 2

        // Question 14: the indentation is misleading, the else still belongs to the inner if
        a = 3; b = -2; x = 0;
        if (a > 0)
            if (b > 0)
                x = 1;
        else
            x = 2;
        System.out.println(x);   // 2

        // Question 15: a is negative, the outer if is false -> x does not change
        a = -4; b = 6; x = 9;
        if (a > 0)
            if (b > 0)
                x = 1;
        else
            x = 2;
        System.out.println(x);   // 9
    }
}

/* Expected output:
0
2
2
9
*/
