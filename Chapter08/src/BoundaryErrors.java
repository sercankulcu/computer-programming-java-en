/*
 * Boundary errors (off-by-one): < and <= differ by one round (Slides 20-22).
 * The loop invariant (Slide 19): at the start of each round sum = 1 + ... + (i - 1).
 * Expected output: "0 1 2 3 4 | rounds: 5", "0 1 2 3 4 5 | rounds: 6", the invariant trace and 10
 */
public class BoundaryErrors {

    public static void main(String[] args) {
        int count = 0;
        for (int i = 0; i < 5; i++) {
            System.out.print(i + " ");
            count++;
        }
        System.out.println("| rounds: " + count);

        count = 0;
        for (int i = 0; i <= 5; i++) {
            System.out.print(i + " ");
            count++;
        }
        System.out.println("| rounds: " + count);

        // Slide 19: the loop invariant
        int n = 4;
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            System.out.println("at the start of i = " + i + " sum = " + sum
                    + " (sum of 1.." + (i - 1) + ")");
            sum += i;
        }
        System.out.println(sum);   // 10
    }
}

/* Expected output:
0 1 2 3 4 | rounds: 5
0 1 2 3 4 5 | rounds: 6
at the start of i = 1 sum = 0 (sum of 1..0)
at the start of i = 2 sum = 1 (sum of 1..1)
at the start of i = 3 sum = 3 (sum of 1..2)
at the start of i = 4 sum = 6 (sum of 1..3)
10
*/
