// Converting a decimal number to binary with recursion: binary(n) = binary(n / 2) + (n % 2)
// (Practice Question 28; Exercise: 13 -> "1101").
// Expected output: "1101 110 1", the same result as Integer.toBinaryString.
public class ToBinary {

	static String binary(int n) {
		if (n < 2) return "" + n;            // base case: 0 or 1
		return binary(n / 2) + (n % 2);      // the upper bits first, then the lowest bit
	}

	public static void main(String[] args) {
		System.out.println(binary(13) + " " + binary(6) + " " + binary(1));   // 1101 110 1
		System.out.println(Integer.toBinaryString(13) + " " + binary(255) + " " + binary(0));   // 1101 11111111 0
	}
}

/* Expected output:
1101 110 1
1101 11111111 0
*/
