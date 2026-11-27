// Backtracking: all subsets with a "choose" and a "don't choose" branch for every element
// (Slide: Subset Generation (backtracking), Code Tracing: Subset Generation).
// Expected output: [1, 2], [1], [2], [] and 8 subsets for {1, 2, 3}
import java.util.ArrayList;
import java.util.List;

public class Subsets {

	static void subsets(int[] a, int i,
						List<Integer> chosen) {
		if (i == a.length) {                 // base case: a decision was made for every element
			System.out.println(chosen);
			return;
		}
		chosen.add(a[i]);                    // choose a[i]
		subsets(a, i + 1, chosen);
		chosen.remove(chosen.size() - 1);    // undo (backtrack)
		subsets(a, i + 1, chosen);           // don't choose a[i]
	}

	public static void main(String[] args) {
		subsets(new int[]{1, 2}, 0, new ArrayList<>());
		System.out.println("---");
		subsets(new int[]{1, 2, 3}, 0, new ArrayList<>());
	}
}

/* Expected output:
[1, 2]
[1]
[2]
[]
---
[1, 2, 3]
[1, 2]
[1, 3]
[1]
[2, 3]
[2]
[3]
[]
*/
