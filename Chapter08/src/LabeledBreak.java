/*
 * A labeled break ends the outer loop too; a plain break ends only the inner loop
 * (Slides 15-16, Practice Question 25).
 * Expected output: labeled: 1 1, 1 2, 1 3, 2 1, done
 *                  plain: 1 1, 1 2, 1 3, 2 1, 3 1, 3 2, 3 3, done (only the i = 2 row is cut short)
 */
public class LabeledBreak {

    public static void main(String[] args) {
        System.out.println("Labeled break:");
        outer:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i * j == 4) break outer;
                System.out.println(i + " " + j);
            }
        }
        System.out.println("done");

        System.out.println("Plain break:");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i * j == 4) break;
                System.out.println(i + " " + j);
            }
        }
        System.out.println("done");
    }
}

/* Expected output:
Labeled break:
1 1
1 2
1 3
2 1
done
Plain break:
1 1
1 2
1 3
2 1
3 1
3 2
3 3
done
*/
