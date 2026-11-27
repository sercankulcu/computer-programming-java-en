/*
 * Decimal to binary: the remainders (n % 2) are added with their place value (1, 10, 100...) (Slide 30).
 * The result is a decimal number that shows the binary digits; it is compared with Integer.toBinaryString.
 * Expected output: 1101 (for 13)
 */
public class DecimalToBinary {

    public static void main(String[] args) {
        int n = 13;
        int bin = 0, place = 1;
        while (n > 0) {
            bin += (n % 2) * place;
            place *= 10;
            n /= 2;
        }
        System.out.println(bin);   // 1101
        System.out.println("Integer.toBinaryString(13) = " + Integer.toBinaryString(13));
    }
}

/* Expected output:
1101
Integer.toBinaryString(13) = 1101
*/
