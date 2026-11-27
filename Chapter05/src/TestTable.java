/*
 * Finding errors with a test table (Getting Started with Java Study Question 32; "Before Coding").
 * The int average gives 77 for (75, 80), expected 77.5; it is fixed with double and / 2.0.
 * Expected: 70,90 -> 80 passed; 0,0 -> 0 passed; 75,80 -> 77 failed (fixed 77.5).
 */
public class TestTable {

    static void test(int n1, int n2, double expected) {
        int avg = (n1 + n2) / 2;            // faulty: two ints are divided
        double correct = (n1 + n2) / 2.0;   // the fix
        String result = (avg == expected) ? "passed" : "failed";
        System.out.println(n1 + ", " + n2 + " -> " + avg + " (expected " + expected + ") " + result
                + "; fixed: " + correct);
    }

    public static void main(String[] args) {
        test(70, 90, 80);
        test(0, 0, 0);
        test(75, 80, 77.5);
    }
}

/* Expected output:
70, 90 -> 80 (expected 80.0) passed; fixed: 80.0
0, 0 -> 0 (expected 0.0) passed; fixed: 0.0
75, 80 -> 77 (expected 77.5) failed; fixed: 77.5
*/
