/**
 * ForDemo shows a simple for-loop that counts down from 3 to 0
 * and then prints a final message.
 *
 * Pre-conditions:
 * - No input required; the program runs deterministically.
 *
 * Post-conditions:
 * - Prints the countdown numbers and a "Blast off!" message.
 */
public class ForDemo
{
	/**
	 * Entry point: runs a countdown using a `for` loop.
	 * @param args unused
	 */
	public static void main (String [] args)
	{
		// `countDown` holds the current value in the countdown sequence
		int countDown;

		// For loop: initialize to 3, continue while >= 0, decrement each iteration
		for (countDown = 3 ; countDown >= 0 ; countDown--) {
			// Print the current countdown number
			System.out.println (countDown);
			System.out.println ("and counting.");
		}

		// After the loop completes, print the final message
		System.out.println ("Blast off!");
	}
}