// Import required classes for file handling, random number generation, and input
import java.io.FileWriter;
import java.util.Random;
import java.util.Scanner;
import java.io.File;

public class TownChallenge {

    public static void main(String[] args) throws Exception {
        // Create a Random object to generate random numbers for scores
        Random random = new Random();


        // -------------------------------
        // STEP 1: READ TOWN NAMES FROM FILE
        // -------------------------------

        // Create a File object representing the towns.txt file (must be in src folder)
        File file = new File("src/towns.txt");

        // Create a Scanner to read from the file
        Scanner fileInput = new Scanner(file);

        // Create an array to store the 8 town names
        String[] towns = new String[8];
        int Counter = 0; // keep track of how many towns have been read

        // Read each line from the file and store it in the array
        while (fileInput.hasNextLine()) {
            towns[Counter] = fileInput.nextLine();  // store the line (town name)
            Counter++;                              // move to next index
        }

        // Always close scanners when done reading files
        fileInput.close();


        // -------------------------------
        // STEP 2: GET USER INPUT
        // -------------------------------

        // Variables for home and away team scores
        int homeScore, awayScore;

        // Scanner to read input from the keyboard
        Scanner keyboard = new Scanner(System.in);

        // Ask the user how many result sets to generate
        System.out.print("How many sets to print?: ");
        int noSets = keyboard.nextInt();

        // Confirm to user what is happening
        System.out.println("Writing " + noSets + " sets: ");


        // -------------------------------
        // STEP 3: PREPARE OUTPUT FILE
        // -------------------------------

        // Create a FileWriter to write match results to a new file called results.txt
        // (overwrites existing file in src folder)
        FileWriter writerResults = new FileWriter("src/results.txt");


        // -------------------------------
        // STEP 4: GENERATE MATCH RESULTS
        // -------------------------------

        // Outer loop runs once for each "set" of matches
        for (int setCounter = 0; setCounter < noSets; setCounter++) {

            // Reset the counters for this set
            int homes = 0, draws = 0, aways = 0;

            // Write a header for this set to the file
            writerResults.write("* * * Set: " + (setCounter + 1) + " * * *\n");

            // Inner loop generates 4 matches per set (8 towns = 4 pairs)
            for (int i = 0; i < 4; i++) {

                // Generate random scores between 0–9
                homeScore = random.nextInt(10);
                awayScore = random.nextInt(10);

                // Write formatted match results line:
                // "%-12s" = left align string in 12 spaces
                // "%3d"   = right align integer in 3 spaces
                writerResults.write(String.format("%-12s %3d %-12s %3d%n",
                        towns[i * 2], homeScore, towns[i * 2 + 1], awayScore));

                // Tally the result type
                if (homeScore > awayScore) {
                    homes++;    // home win
                } else if (homeScore < awayScore) {
                    aways++;    // away win
                } else {
                    draws++;    // draw
                }
            }

            // Write a summary line for this set
            writerResults.write(String.format("Homes %d, Draws %d, Aways %d%n%n", homes, draws, aways));
        }

        // -------------------------------
        // STEP 5: WRAP UP
        // -------------------------------

        // Write a final line to indicate completion
        writerResults.write(String.format("Write complete"));

        // Always close writers when done to prevent file corruption
        writerResults.close();

        // Display confirmation message on console
        System.out.println("Results added to results.txt");
    }
}
