/*
 * Increment and decrement: i++ versus ++i (Variables: "Increment and Decrement"; Practice Questions 18).
 * Postfix uses the value first and then increments; prefix increments first. Expected: "6 5 7" and "4 5 10".
 */
public class IncrementDecrement {
    public static void main(String[] args) {
        int i = 5;
        int a = i++;   // use, then increment
        int b = ++i;   // increment, then use
        i--;
        System.out.println(i + " " + a + " " + b);

        // Question 18
        i = 3;
        a = i++ + 2;
        b = ++i * 2;
        i--;
        System.out.println(i + " " + a + " " + b);
    }
}

/* Expected output:
6 5 7
4 5 10
*/
