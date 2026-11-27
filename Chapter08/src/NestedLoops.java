/*
 * Nested loops: the outer loop is the row, the inner loop is the column (Slides 41-43, Practice Question 26).
 * The inner body runs rows x columns times; the inner start can depend on the outer variable.
 * Expected output: a 3x4 (row,col) table, a 3x3 multiplication table, count = 10
 */
public class NestedLoops {

    public static void main(String[] args) {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 4; col++) {
                System.out.printf("(%d,%d) ", row, col);
            }
            System.out.println();
        }

        // Slide 43: multiplication table
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }

        // Question 26: how many times does the body run? 4 + 3 + 2 + 1 = 10
        int count = 0;
        for (int i = 1; i <= 4; i++) {
            for (int j = i; j <= 4; j++) {
                count++;
            }
        }
        System.out.println(count);
    }
}

/* Expected output:
(0,0) (0,1) (0,2) (0,3)
(1,0) (1,1) (1,2) (1,3)
(2,0) (2,1) (2,2) (2,3)
   1   2   3
   2   4   6
   3   6   9
10
*/
