// Caesar encryption and decryption: shift every letter in the alphabet by shift places (mod 26)
// (Slide: Caesar Encryption and Decryption; Practice Question 27).
// Expected output: "bdclolp", "yazilim" (decryption); Question 27: "mcb".
public class CaesarCipher {

	public static void main(String[] args) {
		String text = "yazilim";
		int shift = 3;
		StringBuilder enc = new StringBuilder();
		for (int i = 0; i < text.length(); i++) {
			char c = text.charAt(i);
			if (c < 'a' || c > 'z') { enc.append(c); continue; }
			int pos = (c - 'a' + shift) % 26;     // wraps to the start after 'z'
			char next = (char) ('a' + pos);
			enc.append(next);
		}
		System.out.println(enc);            // bdclolp

		// Decryption: shift in the opposite direction; + 26 so it does not go negative
		StringBuilder decrypted = new StringBuilder();
		for (int i = 0; i < enc.length(); i++) {
			char c = enc.charAt(i);
			int pos = (c - 'a' - shift + 26) % 26;
			decrypted.append((char) ('a' + pos));
		}
		System.out.println(decrypted);            // yazilim

		// Question 27: shift = 2
		String text2 = "kaz";
		int shift2 = 2;
		StringBuilder enc2 = new StringBuilder();
		for (int i = 0; i < text2.length(); i++) {
			char c = text2.charAt(i);
			int pos = (c - 'a' + shift2) % 26;
			enc2.append((char) ('a' + pos));
		}
		System.out.println(enc2);           // mcb
	}
}

/* Expected output:
bdclolp
yazilim
mcb
*/
