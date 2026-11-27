// Recursion on arrays and strings: array sum with an index parameter, counting characters
// (Practice Questions 17, 31; Exercises).
// Expected output: 13; the number of 'a' in "banana" is 3; the largest element is 9.
public class ArrayRecursion {

	// Question 17: sum(a, i) = a[i] + sum(a, i + 1); base case i == a.length
	static int sum(int[] a, int i) {
		if (i == a.length) return 0;
		return a[i] + sum(a, i + 1);
	}

	// Question 31: look at the first character, continue with the rest of the string
	static int count(String s, char c) {
		if (s.length() == 0) return 0;
		int first = (s.charAt(0) == c) ? 1 : 0;
		return first + count(s.substring(1), c);
	}

	// Extra example: the largest element of an array
	static int largest(int[] a, int i) {
		if (i == a.length - 1) return a[i];
		int rest = largest(a, i + 1);
		return Math.max(a[i], rest);
	}

	public static void main(String[] args) {
		int[] d = {4, 7, 2};
		System.out.println(sum(d, 0));                 // 13
		System.out.println(count("banana", 'a'));      // 3
		System.out.println(largest(new int[]{3, 9, 1, 5}, 0));   // 9
	}
}

/* Expected output:
13
3
9
*/
