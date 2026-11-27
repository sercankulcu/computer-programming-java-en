// Towers of Hanoi: move n-1 disks to the middle peg, the largest to the target, then n-1 disks onto the target
// (Slide: Towers of Hanoi: hanoi(3, 'A', 'C', 'B'); Practice Questions 29, 30; Exercise: n = 4).
// Expected output: "A->C A->B C->B A->C B->A B->C A->C"; 3 lines for 2 disks; move counts 1 3 7 15 31 (2^n - 1).
public class TowersOfHanoi {

	static int moveCounter = 0;

	static void hanoi(int n, char from,
					  char to, char via) {
		if (n == 0) return;
		hanoi(n - 1, from, via, to);
		System.out.print(from + "->" + to + " ");
		hanoi(n - 1, via, to, from);
	}

	// Question 29: with the disk number, every move on its own line
	static void hanoiLines(int n, char from, char to, char via) {
		if (n == 0) return;
		hanoiLines(n - 1, from, via, to);
		System.out.println(n + ": " + from + " -> " + to);
		hanoiLines(n - 1, via, to, from);
	}

	// Only counts the moves without printing
	static void hanoiCount(int n, char from, char to, char via) {
		if (n == 0) return;
		hanoiCount(n - 1, from, via, to);
		moveCounter++;
		hanoiCount(n - 1, via, to, from);
	}

	public static void main(String[] args) {
		hanoi(3, 'A', 'C', 'B');
		System.out.println();

		hanoiLines(2, 'A', 'C', 'B');

		// Question 30 and the exercise: h(n) = 2 h(n - 1) + 1 = 2^n - 1
		for (int n = 1; n <= 5; n++) {
			moveCounter = 0;
			hanoiCount(n, 'A', 'C', 'B');
			System.out.print(moveCounter + " ");
		}
		System.out.println();
	}
}

/* Expected output:
A->C A->B C->B A->C B->A B->C A->C
1: A -> B
2: A -> C
1: B -> C
1 3 7 15 31
*/
