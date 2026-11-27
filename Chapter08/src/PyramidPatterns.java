/*
 * Pyramid patterns (Practice Questions 27-30): in each row first spaces/dashes, then the number of stars
 * depends on the row number. In a pyramid stars = 2 x row - 1.
 * Expected output: a star-dash pattern, a space-star pattern, a pyramid, an inverted pyramid (5 rows)
 */
public class PyramidPatterns {

    // Question 27: star and dash pattern
    public static void draw() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            for (int j = 0; j < 5 - i; j++) {
                System.out.print("-");
            }
            System.out.println();
        }
    }

    // Question 28: space and star pattern (a non-static method on the slide; static here)
    public static void draw2() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < 5 - i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        draw();
        System.out.println();
        draw2();
        System.out.println();

        // Question 29: pyramid
        int rows = 5;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();

        // Question 30: inverted pyramid
        for (int i = rows; i > 0; i--) {
            for (int j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

/* Expected output:
*-----
**----
***---
****--
*****-

 *****
  ****
   ***
    **
     *

    *
   ***
  *****
 *******
*********

*********
 *******
  *****
   ***
    *
*/
