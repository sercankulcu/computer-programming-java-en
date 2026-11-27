/*
 * Grade average and kinds of errors (Introduction to Programming Study Questions 5, 6, 9 and 15).
 * The logic error n1 + n2 + n3 / 3 gives "Average: 185"; the correct value is 81.67.
 * (70, 85, 90) -> Pass: 81.67; (40, 55, 62) -> Fail: 52.33. The division by zero exception is caught.
 */
import java.util.Locale;

public class GradeAverage {

    static void evaluate(int n1, int n2, int n3) {
        double avg = (n1 + n2 + n3) / 3.0;
        if (avg >= 60)
            System.out.printf("Pass: %.2f%n", avg);
        else
            System.out.printf("Fail: %.2f%n", avg);
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);   // use a decimal point

        // Question 9: the division happens before the addition -> logic error
        int n1 = 70, n2 = 85, n3 = 90;
        int avg = n1 + n2 + n3 / 3;
        System.out.println("Average: " + avg);                 // 185
        System.out.printf("Average: %.2f%n", (n1 + n2 + n3) / 3.0);  // 81.67

        // Question 15
        evaluate(70, 85, 90);
        evaluate(40, 55, 62);

        // Question 5: a syntax error is caught by the compiler, the program never runs:
        // System.out.println((x + 2);   // missing ) -> compile error

        // Question 6: division by zero compiles but fails at run time; "End" is not printed
        System.out.println("Hello");
        int x = 10;
        try {
            System.out.println(x / 0);
            System.out.println("End");
        } catch (ArithmeticException e) {
            System.out.println("Run-time error: " + e.getMessage());
        }
    }
}

/* Expected output:
Average: 185
Average: 81.67
Pass: 81.67
Fail: 52.33
Hello
Run-time error: / by zero
*/
