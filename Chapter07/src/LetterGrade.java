/*
 * Multiway decision: an else-if chain stops at the first true condition (Slides 9-10).
 * Practice Question 8 (score = 65 -> D) and Question 9: if the thresholds are written in reverse order,
 * the first condition (>= 60) catches every high score and A/B/C are never given.
 * Expected output: 95 A, 85 B, 72 C, 40 F; 65 -> D; in the reversed chain 95 -> D
 */
public class LetterGrade {

    public static void main(String[] args) {
        int[] scores = {95, 85, 72, 40};
        for (int score : scores) {
            char grade;
            if (score >= 90)      grade = 'A';
            else if (score >= 80) grade = 'B';
            else if (score >= 70) grade = 'C';
            else                  grade = 'F';
            System.out.println(score + " " + grade);
        }

        // Question 8: the chain with a D level added
        int score = 65;
        if (score >= 90) {
            System.out.println("A");
        } else if (score >= 80) {
            System.out.println("B");
        } else if (score >= 70) {
            System.out.println("C");
        } else if (score >= 60) {
            System.out.println("D");                 // 65 -> D
        } else {
            System.out.println("F");
        }

        // Question 9: thresholds in reverse order (a logic error)
        score = 95;
        if (score >= 60) System.out.println("D");     // 95 ends up here too!
        else if (score >= 70) System.out.println("C");
        else if (score >= 80) System.out.println("B");
        else if (score >= 90) System.out.println("A");
        else System.out.println("F");
    }
}

/* Expected output:
95 A
85 B
72 C
40 F
D
D
*/
