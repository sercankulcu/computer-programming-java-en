/*
 * Letter grade, nested decisions (Flowcharts Study Questions 10 and 11).
 * Required table: 90-100 A, 80-89 B, 70-79 C, 60-69 D, 50-59 E, 0-49 F.
 * The proposed (faulty) code forgets the E branch: 85 -> B, 60 -> D, 55 -> F; the fixed code gives 55 -> E.
 * The boundary value 60 also catches the "grade > 60" mistake instead of "grade >= 60".
 */
public class LetterGrade {

    // The code from the flowchart: decisions asked from large to small, the 50-59 E branch is missing
    static String buggyLetter(int grade) {
        if (grade >= 90) return "A";
        else if (grade >= 80) return "B";
        else if (grade >= 70) return "C";
        else if (grade >= 60) return "D";
        else return "F";
    }

    // Fix: "grade >= 50 ?" is added to the No branch of the "grade >= 60 ?" decision
    static String letter(int grade) {
        if (grade >= 90) return "A";
        else if (grade >= 80) return "B";
        else if (grade >= 70) return "C";
        else if (grade >= 60) return "D";
        else if (grade >= 50) return "E";
        else return "F";
    }

    public static void main(String[] args) {
        int[] grades = {85, 60, 55, 42};
        for (int grade : grades)
            System.out.println(grade + " -> buggy: " + buggyLetter(grade) + ", fixed: " + letter(grade));

        // Question 11: boundary value test
        int[] tests = {72, 45, 100, 60};
        for (int grade : tests) {
            String correct = (grade >= 60) ? "Pass" : "Fail";
            String buggy = (grade > 60) ? "Pass" : "Fail";
            System.out.println("grade = " + grade + ": >= 60 -> " + correct + ", > 60 -> " + buggy);
        }
    }
}

/* Expected output:
85 -> buggy: B, fixed: B
60 -> buggy: D, fixed: D
55 -> buggy: F, fixed: E
42 -> buggy: F, fixed: F
grade = 72: >= 60 -> Pass, > 60 -> Pass
grade = 45: >= 60 -> Fail, > 60 -> Fail
grade = 100: >= 60 -> Pass, > 60 -> Pass
grade = 60: >= 60 -> Pass, > 60 -> Fail
*/
