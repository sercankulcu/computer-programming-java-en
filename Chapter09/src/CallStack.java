/*
 * Call stack: main -> avg -> add; every call opens its own frame
 * (Slide 7, Practice Questions 2, 3 and 31). Arguments are evaluated left to right.
 * Expected output: 8, 6, "f1 f2 6", "12 2"
 */
public class CallStack {

    static int counter = 0;

    static int add(int a, int b) {
        return a + b;
    }

    static int avg(int x, int y) {
        int t = add(x, y);
        return t / 2;             // integer division
    }

    // Question 3: a method that prints the order of calls
    static int f(int x) {
        System.out.print("f" + x + " ");
        return x * 2;
    }

    // Question 31: nested calls and a counter
    static int twice(int n) {
        counter++;
        return n * 2;
    }

    public static void main(String[] args) {
        int o = avg(9, 7);
        System.out.println(o);                   // 8

        System.out.println(avg(8, 5));           // 13 / 2 = 6

        System.out.println(f(1) + f(2));         // f1 f2 6

        int r = twice(twice(3));                 // inner call first: 6, then 12
        System.out.println(r + " " + counter);   // 12 2
    }
}

/* Expected output:
8
6
f1 f2 6
12 2
*/
