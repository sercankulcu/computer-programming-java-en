/*
 * In nested loops break and continue affect only the loop they are in
 * (Practice Questions 19-24). Each block is the code of one question.
 * Expected output: "i: .. j: .." lines for each question (summaries in the comments)
 */
public class NestedBreakContinue {

    // Question 19: j == 2 is skipped -> for each i, j = 1, 3
    static void question19() {
        for (int i = 1; i < 4; i++) {
            for (int j = 1; j < 4; j++) {
                if (j == 2) {
                    continue;
                }
                System.out.println("i: " + i + " j: " + j);
            }
        }
    }

    // Question 20: j == 3 is skipped -> i = 3..5, j = 1, 2
    static void question20() {
        for (int i = 3; i < 6; i++) {
            for (int j = 1; j < 4; j++) {
                if (j == 3) {
                    continue;
                }
                System.out.println("i: " + i + " j: " + j);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Question 19");
        question19();
        System.out.println("--- Question 20");
        question20();

        // Question 21: break outside, continue inside -> i = 1, 2; j = 1, 2, 4
        System.out.println("--- Question 21");
        for (int i = 1; i < 4; i++) {
            if (i == 3) {
                break;
            }
            for (int j = 1; j <= 4; j++) {
                if (j == 3) {
                    continue;
                }
                System.out.println("i: " + i + " j: " + j);
            }
        }

        // Question 22: continue outside, break inside -> i = 1, 2, 4; j = 1, 2
        System.out.println("--- Question 22");
        for (int i = 1; i <= 4; i++) {
            if (i == 3) {
                continue;
            }
            for (int j = 1; j <= 4; j++) {
                if (j == 3) {
                    break;
                }
                System.out.println("i: " + i + " j: " + j);
            }
        }

        // Question 23: i == 4 break, j == 3 continue -> i = 2, 3; j = 2, 4
        System.out.println("--- Question 23");
        for (int i = 2; i < 5; i++) {
            if (i == 4) {
                break;
            }
            for (int j = 2; j < 5; j++) {
                if (j == 3) {
                    continue;
                }
                System.out.println("i: " + i + " j: " + j);
            }
        }

        // Question 24: j == 4 continue -> i = 2, 3; j = 2, 3
        System.out.println("--- Question 24");
        for (int i = 2; i < 5; i++) {
            if (i == 4) {
                break;
            }
            for (int j = 2; j < 5; j++) {
                if (j == 4) {
                    continue;
                }
                System.out.println("i: " + i + " j: " + j);
            }
        }
    }
}

/* Expected output:
--- Question 19
i: 1 j: 1
i: 1 j: 3
i: 2 j: 1
i: 2 j: 3
i: 3 j: 1
i: 3 j: 3
--- Question 20
i: 3 j: 1
i: 3 j: 2
i: 4 j: 1
i: 4 j: 2
i: 5 j: 1
i: 5 j: 2
--- Question 21
i: 1 j: 1
i: 1 j: 2
i: 1 j: 4
i: 2 j: 1
i: 2 j: 2
i: 2 j: 4
--- Question 22
i: 1 j: 1
i: 1 j: 2
i: 2 j: 1
i: 2 j: 2
i: 4 j: 1
i: 4 j: 2
--- Question 23
i: 2 j: 2
i: 2 j: 4
i: 3 j: 2
i: 3 j: 4
--- Question 24
i: 2 j: 2
i: 2 j: 3
i: 3 j: 2
i: 3 j: 3
*/
