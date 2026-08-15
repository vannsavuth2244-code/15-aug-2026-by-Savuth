import java.util.Scanner;

/**
 * BooleanDemo reads nonnegative integers from the user and computes their sum.
 * Input ends when the user enters a negative number, which acts as an end marker.
 *
 * Pre-conditions:
 * - User supplies integers via standard input.
 *
 * Post-conditions:
 * - Prints the sum of all nonnegative integers entered.
 */
public class BooleanDemo
{
	/**
	 * Program entry point.
	 * Repeatedly reads integers until a negative value is entered.
	 * @param args command-line arguments (unused)
	 */
	public static void main (String [] args)
	{
		// Inform the user how to provide input
		System.out.println ("Enter nonnegative numbers.");
		System.out.println ("Place a negative number at the end");
		System.out.println ("to serve as an end marker.");

		// Accumulator for the sum of numbers entered
		int sum = 0;

		// `areMore` controls whether we should continue reading values
		boolean areMore = true;

		// Scanner to read integers from standard input
		Scanner keyboard = new Scanner (System.in);

		// Loop: continue while we still expect more nonnegative numbers
		while (areMore)
		{
			int next = keyboard.nextInt ();

			// If the entered value is negative, stop reading further numbers
			if (next < 0)
				areMore = false;
			else
				// Otherwise, add the nonnegative value to the running total
				sum = sum + next;
		}

		// Display the final result (post-condition)
		System.out.println ("The sum of the numbers is " + sum);
	}
}