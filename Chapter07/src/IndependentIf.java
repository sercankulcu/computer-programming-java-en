/*
 * Independent ifs compared with else-if (Slides 11-12, Practice Question 10).
 * With independent ifs every condition is checked separately; else-if stops at the first match.
 * Expected output: "A B C", then "A", then for score = 85 "B C D"
 */
public class IndependentIf {

    public static void main(String[] args) {
        int score = 95;
        System.out.println("Independent ifs (score = 95):");
        if (score >= 90) System.out.println("A");
        if (score >= 80) System.out.println("B");
        if (score >= 70) System.out.println("C");

        System.out.println("else-if (score = 95):");
        if (score >= 90) System.out.println("A");
        else if (score >= 80) System.out.println("B");
        else if (score >= 70) System.out.println("C");

        // Question 10
        score = 85;
        System.out.println("Independent ifs (score = 85):");
        if (score >= 90) System.out.println("A");
        if (score >= 80) System.out.println("B");
        if (score >= 70) System.out.println("C");
        if (score >= 60) System.out.println("D");
    }
}

/* Expected output:
Independent ifs (score = 95):
A
B
C
else-if (score = 95):
A
Independent ifs (score = 85):
B
C
D
*/
