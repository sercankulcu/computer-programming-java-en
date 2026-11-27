// Sum, average and counting the elements above the average
// (Slides: Sum and Average, Counting Elements Above the Average; Practice Questions 18, 19).
// Expected output: "19 4.75", "70.0 3", faulty average 4.0; correct average 4.75, 5.5, NaN.
public class SumAndAverage {

	// Question 18: total / arr.length is integer division; the fractional part is lost
	static double averageFaulty(int[] arr) {
		int total = 0;
		for (int i = 0; i < arr.length; i++)
			total += arr[i];
		double average = total / arr.length;  // FAULTY: int division first, then conversion to double
		return average;
	}

	// Question 19: the correct average with a (double) cast; on an empty array 0.0 / 0 -> NaN
	static double average(int[] arr) {
		int total = 0;
		for (int i = 0; i < arr.length; i++)
			total += arr[i];
		return (double) total / arr.length;
	}

	public static void main(String[] args) {
		// Sum and average (with an empty-array check)
		int[] nums = {4, 7, 2, 6};
		int total = 0;
		for (int value : nums) total += value;
		double average = 0;
		if (nums.length > 0)
			average = (double) total / nums.length;
		System.out.println(total + " " + average);      // 19 4.75

		// Counting the elements above the average
		int[] grades = {60, 75, 90, 45, 80};
		int total2 = 0;
		for (int x : grades) total2 += x;
		double avg = (double) total2 / grades.length;
		int above = 0;
		for (int x : grades)
			if (x > avg) above++;
		System.out.println(avg + " " + above);          // 70.0 3

		System.out.println(averageFaulty(new int[]{4, 7, 2, 6}));  // 4.0 (wrong)
		System.out.println(average(new int[]{4, 7, 2, 6}));        // 4.75
		System.out.println(average(new int[]{5, 6}));              // 5.5
		System.out.println(average(new int[0]));                   // NaN
	}
}

/* Expected output:
19 4.75
70.0 3
4.0
4.75
5.5
NaN
*/
