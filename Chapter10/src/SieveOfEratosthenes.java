// Sieve of Eratosthenes: primes up to 20 with a boolean array
// (Slide: Sieve of Eratosthenes (boolean array)).
// Expected output: 2 3 5 7 11 13 17 19
public class SieveOfEratosthenes {

	public static void main(String[] args) {
		int n = 20;
		boolean[] composite = new boolean[n + 1];   // all start as false
		for (int i = 2; i * i <= n; i++)
			if (!composite[i])
				for (int k = i * i; k <= n; k += i)
					composite[k] = true;            // multiples of i are not prime
		for (int i = 2; i <= n; i++)
			if (!composite[i]) System.out.print(i + " ");
		System.out.println();
	}
}

/* Expected output:
2 3 5 7 11 13 17 19
*/
