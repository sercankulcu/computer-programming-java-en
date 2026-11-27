/*
 * char arithmetic: letters are numbers (Variables: "char Arithmetic"; Practice Questions 5).
 * 'A' = 65; c++ -> 'B'; c + 1 becomes an int. Expected: "B 67 C" and "D 70 F".
 */
public class CharArithmetic {
    public static void main(String[] args) {
        char c = 'A';
        c++;
        int k = c + 1;
        char d = (char) (c + 1);
        // char d2 = c + 1;   // does not compile: int -> char is not implicit
        System.out.println(c + " " + k + " " + d);

        // Question 5
        char c2 = 'C';
        c2++;
        int k2 = c2 + 2;
        char d2 = (char) k2;
        System.out.println(c2 + " " + k2 + " " + d2);

        System.out.println((int) 'A');   // 65
    }
}

/* Expected output:
B 67 C
D 70 F
65
*/
