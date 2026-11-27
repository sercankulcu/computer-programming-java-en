/*
 * Nested loops, continue and break (Flowcharts: "Nested Loops Step by Step";
 * Study Questions 22, 23, 24, 25, 26). 2 x 2 multiplication table "1 2 / 2 4";
 * skipping j == 2 gives 6 lines; the triangle pattern has 10 stars; draw() prints a star-and-dash pattern.
 */
public class NestedLoops {

    // Question 25: i + 1 stars, 5 - i dashes
    static void draw() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j <= i; j++)
                System.out.print("*");
            for (int j = 0; j < 5 - i; j++)
                System.out.print("-");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // Small multiplication table: outer i = 1, 2; inner j = 1, 2
        for (int i = 1; i <= 2; i++) {
            for (int j = 1; j <= 2; j++)
                System.out.print(i * j + " ");
            System.out.println();   // end of line
        }

        System.out.println("--- Question 22 ---");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (j == 2) continue;   // skip
                System.out.print("i: " + i + " j: " + j);
                System.out.println();
            }
        }

        System.out.println("--- Question 23 ---");
        for (int i = 1; i <= 4; i++) {
            if (i == 3) continue;       // skip: the inner loop does not run at all in this round
            for (int j = 1; j <= 4; j++) {
                if (j == 3) break;      // exit: the inner loop ends completely
                System.out.println("i: " + i + " j: " + j);
            }
        }

        System.out.println("--- Question 24 ---");
        int stars = 0;
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
                stars++;
            }
            System.out.println();
        }
        System.out.println(stars + " stars");   // 10

        System.out.println("--- Question 25 ---");
        draw();

        System.out.println("--- Question 26 ---");
        for (int i = 2; i <= 4; i++) {
            if (i == 4) break;
            for (int j = 2; j <= 4; j++) {
                if (j == 4) continue;
                System.out.println("i: " + i + " j: " + j);
            }
        }
    }
}

/* Expected output:
1 2
2 4
--- Question 22 ---
i: 1 j: 1
i: 1 j: 3
i: 2 j: 1
i: 2 j: 3
i: 3 j: 1
i: 3 j: 3
--- Question 23 ---
i: 1 j: 1
i: 1 j: 2
i: 2 j: 1
i: 2 j: 2
i: 4 j: 1
i: 4 j: 2
--- Question 24 ---
*
**
***
****
10 stars
--- Question 25 ---
*-----
**----
***---
****--
*****-
--- Question 26 ---
i: 2 j: 2
i: 2 j: 3
i: 3 j: 2
i: 3 j: 3
*/
