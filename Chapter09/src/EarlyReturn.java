/*
 * Early return: return ends the method immediately (Slides 11-12, Practice Questions 9-10).
 * Question 10: printing an error message does not stop the method; without return the calculation continues and returns 1.
 * Expected output: 7; "-1 0 1"; "Number cannot be negative." and "factorial of -3: 1"
 */
public class EarlyReturn {

    static void printPositive(int num) {
        if (num <= 0) return;
        System.out.println(num);
    }

    // Question 9
    static int classify(int n) {
        if (n < 0) return -1;
        if (n == 0) return 0;
        return 1;
    }

    // Question 10: a warning is printed but there is no return
    public static long factorial(int num) {
        if (num < 0) {
            System.out.println("Number cannot be negative.");
            // fix: an early return such as return -1; belongs here
        }
        long result = 1;
        for (int i = 1; i <= num; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        printPositive(-3);    // prints nothing
        printPositive(7);     // 7

        System.out.println(classify(-7) + " "
            + classify(0) + " " + classify(4));   // -1 0 1

        int num = -3;
        System.out.println("factorial of " + num + ": "
            + factorial(num));
    }
}

/* Expected output:
7
-1 0 1
Number cannot be negative.
factorial of -3: 1
*/
