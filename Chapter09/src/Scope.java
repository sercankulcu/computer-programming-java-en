/*
 * Local scope and shadowing (Slides 22-24, Practice Questions 20-22).
 * A variable declared in a block is not visible outside it; a local variable shadows a static field of the same name;
 * variables with the same name in different methods are separate boxes.
 * Expected output: 6; 4, 10, 4, 11; "3 16"
 */
public class Scope {

    static int x = 10;           // static field (class level)

    static int calc(int n) {
        int sum = 0;
        if (n > 0) {
            int part = n * 2;    // visible only inside the if block
            sum += part;
        }
        // return sum + part;    // ERROR (Question 20): cannot find symbol part
        return sum;
    }

    // Question 21: the local x shadows the static x
    static void g() {
        int x = 3;
        x++;
        System.out.println(x);
    }

    // Question 22
    static int square(int a) {
        int b = a * a;
        return b;
    }

    public static void main(String[] args) {
        System.out.println(calc(3));   // 6

        // Slide 24: the same name cannot be declared twice in the same local scope
        // int y = 1;
        // if (y > 0) {
        //     int y = 5;   // ERROR: variable y is already defined
        // }

        g();                    // 4
        System.out.println(x);  // 10
        x = x + 1;
        g();                    // 4 (every call gets a new local x = 3)
        System.out.println(x);  // 11

        int a = 3, b = 4;
        b = square(b);
        System.out.println(a + " " + b);   // 3 16
    }
}

/* Expected output:
6
4
10
4
11
3 16
*/
