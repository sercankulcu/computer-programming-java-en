// Recursion without a base case: every call adds a frame to the stack, finally a StackOverflowError
// (Slides: The Call Stack, StackOverflowError, Code Tracing: StackOverflowError).
// Expected output: "StackOverflowError caught, depth reached: ..." (the number depends on the JVM stack size).
public class StackOverflow {

	static int depth = 0;

	static void forever(int n) {
		depth = n;                   // record how many frames were opened
		forever(n + 1);              // no base case!
	}

	public static void main(String[] args) {
		try {
			forever(0);
		} catch (StackOverflowError e) {
			// Normally the program ends with this error; it is caught here to demonstrate it
			System.out.println("StackOverflowError caught, depth reached: " + depth);
		}
	}
}

/* Note: the output of this program varies on every run (it depends on the JVM stack size);
   the block below is one sample run. */
/* Expected output:
StackOverflowError caught, depth reached: 29450
*/
