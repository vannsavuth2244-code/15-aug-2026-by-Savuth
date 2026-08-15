import java.util.Scanner;

// Demonstrates a simple while-loop that counts from 1 up to a user-provided number.
public class WhileDemo
{
	public static void main (String [] args)
	{
		// `count` is the loop counter; `number` is the upper limit entered by the user.
		int count, number;

		System.out.println ("Enter a number");

		// Create a Scanner to read input from standard input (the console).
		Scanner keyboard = new Scanner (System.in);

		// Read an integer value from the user and store it in `number`.
		number = keyboard.nextInt ();

		// Initialize loop counter to 1 (we'll count starting at 1).
		count = 1; // loop variable

		// Continue looping while `count` is less than or equal to the user-provided `number`.
		while (count <= number) // control expression
		{
			// Print the current value of `count` followed by a comma and space.
			System.out.print (count + ", ");

			// Increment the counter; eventually this will make the while condition false.
			count++; // increment loop counter
		}

		// Print a newline after the loop finishes.
		System.out.println ();

		// Final message after counting.
		System.out.println ("Buckle my shoe.");
	}
}