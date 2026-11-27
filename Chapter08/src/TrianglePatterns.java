/*
 * Patterns: growing triangle, right-aligned triangle, number triangle, hollow square (Slides 45-54).
 * Numbers by row (Slide 49): spaces = n - row, characters = row.
 * Practice Question 32: if println is put in the inner loop, every star goes on its own line.
 */
public class TrianglePatterns {

    public static void main(String[] args) {
        // Growing triangle (n = 4)
        int n = 4;
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();

        // Right-aligned triangle (n = 3)
        n = 3;
        for (int row = 1; row <= n; row++) {
            for (int space = 0; space < n - row; space++)
                System.out.print(" ");
            for (int star = 0; star < row; star++)
                System.out.print("*");
            System.out.println();
        }
        System.out.println();

        // Number triangle (n = 4)
        n = 4;
        for (int row = 1; row <= n; row++) {
            for (int value = 1; value <= row; value++) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
        System.out.println();

        // Hollow square (n = 4)
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || i == n - 1 || j == 0 || j == n - 1)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
        System.out.println();

        // Question 32: println in the wrong place -> 1 + 2 + 3 = 6 lines, a single * on each
        n = 3;
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
                System.out.println();
            }
        }
    }
}

/* Expected output:
*
**
***
****

  *
 **
***

1
1 2
1 2 3
1 2 3 4

****
*  *
*  *
****

*
*
*
*
*
*
*/
