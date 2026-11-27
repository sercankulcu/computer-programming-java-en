/*
 * Compile errors related to return (Slide 13): the faulty versions are in comments,
 * the corrected versions run.
 *  - Every path needs a return: "missing return statement"
 *  - A double does not convert to int by itself: "possible lossy conversion from double to int"
 * Expected output: 1, 0, 2
 */
public class CompileErrors {

    // FAULTY: no return for n <= 0
    // static int check(int n) {
    //     if (n > 0) {
    //         return 1;
    //     }
    // }

    static int check(int n) {
        if (n > 0) {
            return 1;
        }
        return 0;                 // a value on every path
    }

    // FAULTY: 2.5 does not fit in an int
    // static int f() {
    //     return 2.5;
    // }

    static int f() {
        return (int) 2.5;         // explicit cast: 2 (the fractional part is dropped)
    }

    public static void main(String[] args) {
        System.out.println(check(5));    // 1
        System.out.println(check(-5));   // 0
        System.out.println(f());         // 2
    }
}

/* Expected output:
1
0
2
*/
