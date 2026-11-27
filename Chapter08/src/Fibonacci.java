/*
 * The Fibonacci sequence: the two previous values are kept and shifted in every round (Slides 37-38).
 * Expected output: "0 1 1 2 3" (terms = 5) and "0 1 1 2 3 5 8 13 21 34" (terms = 10)
 */
public class Fibonacci {

    public static void main(String[] args) {
        int[] termCounts = {5, 10};
        for (int terms : termCounts) {
            long a = 0, b = 1;
            for (int i = 0; i < terms; i++) {
                System.out.print(a + " ");
                long next = a + b;
                a = b;
                b = next;
            }
            System.out.println();
        }
    }
}

/* Expected output:
0 1 1 2 3
0 1 1 2 3 5 8 13 21 34
*/
