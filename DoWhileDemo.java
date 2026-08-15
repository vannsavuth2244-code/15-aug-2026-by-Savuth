import java.util.Scanner;

/**
 * DoWhileDemo demonstrates a do-while loop that prints numbers
 * starting from 1 up to a user-specified limit.
 *
 * Pre-conditions:
 * - The user enters an integer value when prompted.
 *
 * Post-conditions:
 * - The program prints the sequence 1..n followed by a closing message.
 */
public class DoWhileDemo
{
	/**
	 * Entry point: reads an integer and prints numbers using a do-while loop.
	 * @param args unused
	 */
	public static void main (String [] args)
	{
		// `count` will hold the current number printed; `number` is the user's limit
		int count, number;

		System.out.println ("Enter a number");

		// Read user input from the console
		Scanner keyboard = new Scanner (System.in);
		number = keyboard.nextInt ();

		// Start counting from 1
		count = 1;

		// The do-while loop executes the body at least once, then checks the condition
		do
		{
			// Print current counter followed by a comma and space
			System.out.print (count + ", ");

			// Increment counter so the loop progresses toward termination
			count++;
		}
		while (count <= number);

		// Print a newline and a final message after the loop finishes
		System.out.println ();
		System.out.println ("Buckle my shoe.");
	}
}
