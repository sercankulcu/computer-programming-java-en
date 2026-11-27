/*
 * The x, y, z compound assignment chain (Variables Practice Questions 19-24).
 * The same code runs with different starting values; x /= 4 is integer division.
 * Last lines: (7,8,-4) x: 16 y: 4; (5,10,-3) x: 28 y: 7; (5,5) x: 5 y: 2; (6,6) x: 9 y: 3; (7,7) x: 15 y: 4; (8,8) x: 21 y: 5.
 */
public class CompoundAssignmentChain {

    static void run(int x, int y, int decrease) {
        System.out.println("--- x = " + x + ", y = " + y + ", y -= " + decrease + " ---");
        x = x + y;
        System.out.println("x: " + x + " y: " + y);
        int z = x++;
        System.out.println("x: " + x + " z: " + z);
        y -= decrease;
        System.out.println("x: " + x + " y: " + y);
        x *= y;
        System.out.println("x: " + x + " y: " + y);
        x /= 4;
        System.out.println("x: " + x + " y: " + y);
    }

    public static void main(String[] args) {
        run(7, 8, 4);    // Question 19
        run(5, 10, 3);   // Question 20
        run(5, 5, 3);    // Question 21
        run(6, 6, 3);    // Question 22
        run(7, 7, 3);    // Question 23
        run(8, 8, 3);    // Question 24
    }
}

/* Expected output:
--- x = 7, y = 8, y -= 4 ---
x: 15 y: 8
x: 16 z: 15
x: 16 y: 4
x: 64 y: 4
x: 16 y: 4
--- x = 5, y = 10, y -= 3 ---
x: 15 y: 10
x: 16 z: 15
x: 16 y: 7
x: 112 y: 7
x: 28 y: 7
--- x = 5, y = 5, y -= 3 ---
x: 10 y: 5
x: 11 z: 10
x: 11 y: 2
x: 22 y: 2
x: 5 y: 2
--- x = 6, y = 6, y -= 3 ---
x: 12 y: 6
x: 13 z: 12
x: 13 y: 3
x: 39 y: 3
x: 9 y: 3
--- x = 7, y = 7, y -= 3 ---
x: 14 y: 7
x: 15 z: 14
x: 15 y: 4
x: 60 y: 4
x: 15 y: 4
--- x = 8, y = 8, y -= 3 ---
x: 16 y: 8
x: 17 z: 16
x: 17 y: 5
x: 85 y: 5
x: 21 y: 5
*/
