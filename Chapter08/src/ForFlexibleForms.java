/*
 * Flexible forms of the for loop (Slides 6-7, Practice Questions 7-8):
 * for(;;) + break with all three parts empty, i++ and ++i making no difference in the update part,
 * reading the loop variable after the loop when it is declared outside.
 * Expected output: 3, "0 1 2" twice, 6
 */
public class ForFlexibleForms {

    public static void main(String[] args) {
        int k = 0;
        for (;;) {              // all three parts are empty: the condition counts as true
            k++;
            if (k == 3) break;  // an exit condition is required
        }
        System.out.println(k);  // 3

        // Slide 7 / Question 8: i++ and ++i are the same in the update part
        for (int i = 0; i < 3; i++) System.out.print(i + " ");   // 0 1 2
        System.out.println();
        for (int i = 0; i < 3; ++i) System.out.print(i + " ");   // 0 1 2
        System.out.println();

        // Question 7: continue does not end the loop; i grows until the condition is false
        int i = 0;
        for (i = 1; i < 6; i++) {
            if (i > 3)
                continue;
        }
        System.out.println(i);  // 6
    }
}

/* Expected output:
3
0 1 2
0 1 2
6
*/
