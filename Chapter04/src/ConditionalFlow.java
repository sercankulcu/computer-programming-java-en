/*
 * Conditional flow: two paths leave the decision symbol, only one is followed in each run
 * (Flowcharts: "Conditional Flow"; Study Questions 8, 9, 13). grade 72 -> Pass, 45 -> Fail,
 * 60 -> Pass; x = 3 -> B, x = 8 -> A; 0 -> even; nested decision: 6 even, 0 Not positive, -3 Not positive, 7 odd.
 */
public class ConditionalFlow {

    static void evaluateGrade(int grade) {
        if (grade >= 60)
            System.out.println("grade = " + grade + ": Pass");
        else
            System.out.println("grade = " + grade + ": Fail");
    }

    // Question 8: if-else
    static void aOrB(int x) {
        if (x > 5)
            System.out.println("x = " + x + ": A");
        else
            System.out.println("x = " + x + ": B");
    }

    // Question 9 and Exercise: odd or even?
    static void oddOrEven(int number) {
        if (number % 2 == 0)
            System.out.println(number + ": even");
        else
            System.out.println(number + ": odd");
    }

    // Question 13: the second decision is asked only on the Yes branch of the first
    static void nestedDecision(int a) {
        if (a > 0) {
            if (a % 2 == 0)
                System.out.println("a = " + a + ": even");
            else
                System.out.println("a = " + a + ": odd");
        } else {
            System.out.println("a = " + a + ": Not positive");
        }
    }

    public static void main(String[] args) {
        evaluateGrade(72);
        evaluateGrade(45);
        evaluateGrade(60);   // boundary value

        aOrB(3);
        aOrB(8);

        int[] numbers = {7, 15, 0, 21};
        for (int s : numbers) oddOrEven(s);

        int[] inputs = {6, 0, -3, 7};
        for (int a : inputs) nestedDecision(a);
    }
}

/* Expected output:
grade = 72: Pass
grade = 45: Fail
grade = 60: Pass
x = 3: B
x = 8: A
7: odd
15: odd
0: even
21: odd
a = 6: even
a = 0: Not positive
a = -3: Not positive
a = 7: odd
*/
