/*
 * The swap trap: a and b are swapped inside the method but they are copies
 * (Slide 16, Practice Question 15). In Java we cannot swap two primitive variables with a method.
 * Expected output: "inside swap: 5 3", then "3 5"
 */
public class SwapTrap {

    static void swap(int a, int b) {
        int t = a;
        a = b;
        b = t;
        System.out.println("inside swap: " + a + " " + b);   // 5 3
    }

    public static void main(String[] args) {
        int x = 3, y = 5;
        swap(x, y);
        System.out.println(x + " " + y);   // 3 5
    }
}

/* Expected output:
inside swap: 5 3
3 5
*/
