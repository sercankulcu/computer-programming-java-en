/*
 * Variable number of arguments (varargs): int... s is an array inside the method (Slides 19-21).
 * The empty call add() receives an empty array and returns 0.
 * Expected output: 6, 0, 9
 */
public class Varargs {

    static int add(int... s) {
        int t = 0;
        for (int v : s) t += v;
        return t;
    }

    public static void main(String[] args) {
        System.out.println(add(1, 2, 3));            // 6
        System.out.println(add());                   // 0
        System.out.println(add(new int[]{4, 5}));    // 9
    }
}

/* Expected output:
6
0
9
*/
