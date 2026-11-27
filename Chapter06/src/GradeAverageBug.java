/*
 * The grade average bug (Variables Practice Questions 13; exercise 3).
 * total / 3 is integer division: a1 = 81.0; a2 = 81.66666666666667 (correct); a3 = 81.0.
 */
public class GradeAverageBug {
    public static void main(String[] args) {
        int n1 = 70, n2 = 85, n3 = 90;
        int total = n1 + n2 + n3;
        double a1 = total / 3;
        double a2 = total / 3.0;
        double a3 = (double) (total / 3);
        System.out.println(a1);
        System.out.println(a2);
        System.out.println(a3);
        System.out.println((double) total / 3);   // the other fix
    }
}

/* Expected output:
81.0
81.66666666666667
81.0
81.66666666666667
*/
