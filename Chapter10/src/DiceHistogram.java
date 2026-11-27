// Frequency counting: dice histogram and filling an array with random numbers
// (Slide: Frequency Counting: Dice Histogram; Practice Question 27).
// Expected output: "1: *", "3: ***", "6: **" (the others empty); then 5 numbers (0-99) from a fixed seed (42).
import java.util.Arrays;
import java.util.Random;

public class DiceHistogram {

	// Question 27: nextInt(100) gives a value from 0 inclusive to 100 exclusive. For repeatable output
	// new Random(42) with a fixed seed is used instead of new Random() from the slide.
	static int[] createAndFillArray(int size) {
		int[] arr = new int[size];
		Random random = new Random(42);
		for (int i = 0; i < arr.length; i++) {
			arr[i] = random.nextInt(100);
		}
		return arr;
	}

	public static void main(String[] args) {
		int[] rolls = {3, 6, 3, 1, 6, 3};
		int[] count = new int[7];        // index 0 is unused; count[die] is the frequency of that die
		for (int die : rolls)
			count[die]++;
		for (int y = 1; y <= 6; y++) {
			System.out.print(y + ": ");
			for (int k = 0; k < count[y]; k++)
				System.out.print("*");
			System.out.println();
		}

		int[] d = createAndFillArray(5);
		System.out.println(d.length + " " + Arrays.toString(d));
	}
}

/* Expected output:
1: *
2:
3: ***
4:
5:
6: **
5 [30, 63, 48, 84, 70]
*/
