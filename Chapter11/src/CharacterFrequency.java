// Character frequency: counting in an int[26] array with the index c - 'a'
// (Slide: Character Frequency (int[26]); Practice Question 28).
// Expected output: "a: 2", "k: 2", "v: 1"; Question 28: "a3 n2 s1".
public class CharacterFrequency {

	public static void main(String[] args) {
		String s = "kavak";
		int[] frequency = new int[26];
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (c < 'a' || c > 'z') continue;
			frequency[c - 'a']++;          // 'a' -> 0, 'b' -> 1, ...
		}
		for (int k = 0; k < 26; k++)
			if (frequency[k] > 0)
				System.out.println((char) ('a' + k)
						+ ": " + frequency[k]);

		// Question 28
		String t = "ananas";
		int[] frequency2 = new int[26];
		for (int i = 0; i < t.length(); i++)
			frequency2[t.charAt(i) - 'a']++;
		for (int k = 0; k < 26; k++)
			if (frequency2[k] > 0)
				System.out.print((char) ('a' + k) + "" + frequency2[k] + " ");
		System.out.println();
	}
}

/* Expected output:
a: 2
k: 2
v: 1
a3 n2 s1
*/
