/*
 * Breaking a problem down: max3 calls the two-number max twice (Slides 27, 38).
 * Expected output: 9
 */
public class Max3 {

    static int max(int a, int b) {
        if (a > b) return a;
        return b;
    }

    static int max3(int a, int b, int c) {
        return max(max(a, b), c);
    }

    public static void main(String[] args) {
        System.out.println(max3(4, 9, 7));   // 9
    }
}

/* Expected output:
9
*/
