/*
 * The largest and smallest of three numbers (Flowcharts: "Largest of Three Numbers Step by Step";
 * Study Question 12). The first candidate is a, every decision is asked once.
 * (4, 9, 7) -> 9; (3, 2, 8) -> 8; smallest (8, 3, 5) -> 3.
 */
public class LargestOfThree {

    static int largest(int a, int b, int c) {
        int max = a;
        if (b > max) max = b;
        if (c > max) max = c;
        return max;
    }

    static int smallest(int a, int b, int c) {
        int min = a;
        if (b < min) min = b;
        if (c < min) min = c;
        return min;
    }

    public static void main(String[] args) {
        System.out.println(largest(4, 9, 7));   // 9
        System.out.println(largest(3, 2, 8));   // 8
        System.out.println(smallest(8, 3, 5));  // 3
    }
}

/* Expected output:
9
8
3
*/
