import java.util.Scanner;

/**
 * RoachPopulation simulates the exponential growth of a roach population
 * until the combined volume of the roaches fills the house.
 *
 * Pre-conditions:
 * - The user provides the house volume in cubic feet (positive number).
 * - The user provides the starting number of roaches .
 *
 * Post-conditions:
 * - Prints the number of weeks required to fill the house, the final roach
 *   population, and the total roach volume in cubic feet.
 */
public class RoachPopulation {

    /**
     * Program entry point.
     * Reads inputs, simulates weekly growth, and prints results.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Constants: weekly growth rate and volume per roach (cubic feet)
        final double GROWTH_RATE = 0.95;      // each week adds 95% of current population
        final double ONE_BUG_VOLUME = 0.002;  // cubic feet occupied by one roach

        // Variables for inputs and simulation state
        double houseVolume;      // cubic feet available in the house (input)
        double startPopulation;   // starting roach count (input)
        int countWeeks;          // number of weeks elapsed (output)
        double population;       // current roach population during simulation
        double totalBugVolume;   // combined volume of all roaches (cubic feet)
        double newBugs;          // roaches added in the current week
        double newBugVolume;     // volume contributed by newly added roaches

        // ----- Pre: read inputs from the user -----
        System.out.print("Enter the volume of the house (cubic feet): ");
        houseVolume = input.nextDouble();

        System.out.print("Enter the starting number of roaches: ");
        startPopulation = input.nextDouble();

        // Initialize simulation state
        population = startPopulation;
        totalBugVolume = population * ONE_BUG_VOLUME;
        countWeeks = 0;

        // ----- Simulation: loop until roach volume reaches house volume -----
        while (totalBugVolume < houseVolume) {
            // Calculate new roaches for this week, and their volume
            newBugs = population * GROWTH_RATE;
            newBugVolume = newBugs * ONE_BUG_VOLUME;

            // Update totals for the next iteration
            population = population + newBugs;
            totalBugVolume = totalBugVolume + newBugVolume;

            countWeeks++; // advance one week
        }

        // ----- Post: simulation finished, display results -----
        System.out.println("\n--- Roach Population Results ---");
        System.out.println("Starting population: " + startPopulation);
        System.out.println("House volume: " + houseVolume + " cubic feet");
        System.out.println("Number of weeks: " + countWeeks);
        System.out.println("Final roach population: " + population);
        System.out.println("Total roach volume: " + totalBugVolume + " cubic feet");

        input.close();
    }
}