/*
 * Method definition and call: the parameters (a, b) receive copies of the arguments (5, 3),
 * the return value takes the place of the call (Slides 5-6, Practice Question 1).
 * Expected output: 8
 */
public class MethodDefinition {

    static int add(int a, int b) {
        int sum = a + b;
        return sum;
    }

    public static void main(String[] args) {
        int total = add(5, 3);
        System.out.println(total);   // 8
    }
}

/* Expected output:
8
*/
