/*
 * Pure method and side effect (Slide 40): square(x) returns a value that can be used in other calculations;
 * printSquare(x) only prints to the screen. The built-in Math methods are pure methods too (Slide 25).
 * Expected output: 16, 25 (square(3) + square(4)), 16; Math: 7 9 4.0 1024.0 3
 */
public class PureMethod {

    static int square(int x) {
        return x * x;
    }

    static void printSquare(int x) {
        System.out.println(x * x);
    }

    public static void main(String[] args) {
        System.out.println(square(4));              // 16
        System.out.println(square(3) + square(4));  // 25: the result can be used in a calculation
        printSquare(4);                             // 16: only prints to the screen
        // int t = printSquare(3) + printSquare(4); // ERROR: void gives no value

        // Slide 25: commonly used Math methods
        System.out.println(Math.abs(-7) + " " + Math.max(3, 9) + " "
                + Math.sqrt(16) + " " + Math.pow(2, 10) + " " + Math.round(2.5));
    }
}

/* Expected output:
16
25
16
7 9 4.0 1024.0 3
*/
