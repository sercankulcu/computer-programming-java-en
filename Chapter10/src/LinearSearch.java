// Linear search: comparing the elements one by one from start to end
// (Slide: Linear Search: search(d, 6); Practice Question 30).
// Expected output: 2 and -1
public class LinearSearch {

	static int search(int[] arr, int target) {
		for (int i = 0; i < arr.length; i++)
			if (arr[i] == target) return i;
		return -1;                    // not found
	}

	public static void main(String[] args) {
		int[] d = {8, 3, 6, 2};
		System.out.println(search(d, 6));   // 2
		System.out.println(search(d, 5));   // -1 (Question 30)
	}
}

/* Expected output:
2
-1
*/
