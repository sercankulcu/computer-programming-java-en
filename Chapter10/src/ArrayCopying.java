// Reference copy (b = a) versus element copy (clone, copyOf, copyOfRange, System.arraycopy)
// (Slides: Array Copying, Code Tracing: Reference Copy and Element Copy; Practice Questions 8, 9).
// Expected output: "99", "2 50", "9 7 50 3", "[2, 3, 0]", "false", "[0, 1, 2, 3, 0]".
import java.util.Arrays;

public class ArrayCopying {

	public static void main(String[] args) {
		int[] a = {1, 2, 3};
		int[] b = a;                  // no new array; a second reference to the same object
		b[0] = 99;
		System.out.println(a[0]);     // 99
		int[] c = a.clone();          // new array, elements copied
		c[1] = 50;
		System.out.println(a[1] + " " + c[1]);   // 2 50

		// Question 8 (p, q, r so the variable names do not clash)
		int[] p = {1, 2, 3};
		int[] q = p;
		q[0] = 9;
		int[] r = p.clone();
		r[1] = 50;
		p[2] = 7;
		System.out.println(p[0] + " " + q[2] + " " + r[1] + " " + r[2]);   // 9 7 50 3

		// Question 9: copyOf pads with zeros when it extends; in copyOfRange the end index is excluded
		int[] x = {1, 2, 3};
		int[] y = Arrays.copyOf(x, 5);
		int[] z = Arrays.copyOfRange(y, 1, 4);
		System.out.println(Arrays.toString(z));  // [2, 3, 0]
		System.out.println(x == y);              // false

		// System.arraycopy(source, sourceStart, target, targetStart, count)
		int[] target = new int[5];
		System.arraycopy(x, 0, target, 1, 3);
		System.out.println(Arrays.toString(target));   // [0, 1, 2, 3, 0]
	}
}

/* Expected output:
99
2 50
9 7 50 3
[2, 3, 0]
false
[0, 1, 2, 3, 0]
*/
