/*
 * Method overloading: same name, different parameter list (Slides 17-18, Practice Question 17).
 * Two methods that differ only in return type cannot be defined. The compiler picks the best signature:
 * char -> int widens, long -> double widens (long -> int does not).
 * Expected output: 16, 15; int 5, double 5.0, two 7, int 65, double 7.0
 */
public class Overloading {

    static int area(int side) {
        return side * side;
    }

    static int area(int w, int h) {
        return w * h;
    }

    // ERROR: only the return type differs -> "method area(int) is already defined"
    // static double area(int side) { ... }

    // Question 17
    static void print(int x) {
        System.out.println("int " + x);
    }

    static void print(double x) {
        System.out.println("double " + x);
    }

    static void print(int a, int b) {
        System.out.println("two " + (a + b));
    }

    public static void main(String[] args) {
        System.out.println(area(4));      // 16
        System.out.println(area(3, 5));   // 15

        print(5);
        print(5.0);
        print(3, 4);
        print('A');                       // char -> int: int 65
        print(7L);                        // long -> double: double 7.0
    }
}

/* Expected output:
16
15
int 5
double 5.0
two 7
int 65
double 7.0
*/
