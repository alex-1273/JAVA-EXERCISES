import java.util.LinkedList;
import java.util.Random;

public class ListComplexityTest {

    public static void main(String[] args) {

        Random rand = new Random();
        System.out.printf("%-10s %-15s %-15s %-15s %-15s%n",
                "N", "Total Add (ns)", "Avg Add (ns)", "Total Remove (ns)", "Avg Remove (ns)");//formatting
        System.out.println("--------------------------------------------------------------------------");


        for (int n = 1; n <= 100000; n*=10) { //MULTIPLIES N BY 10 UNTIL 100000. starts with 1 to remove first value

            LinkedList<Integer> myList = new LinkedList<>();

            //ADDING
            long addStart = System.nanoTime(); //START TIMER

            for (int i = 0; i < n; i++) {
                myList.add(rand.nextInt(n*10));
            }

            long addDuration =  System.nanoTime() - addStart;
            double avgAddTime = (double) addDuration / n; //double for % format

            //REMOVING
            long remStart = System.nanoTime(); //START TIMER

            for (int i = 0; i < n; i++) {
                int value = rand.nextInt(n * 10);
                myList.remove((Integer) value); //removes first occurrence if found

            }

            long remDuration =  System.nanoTime() - remStart;
            double avgRemTime = (double) remDuration / n; //double for % format


            //OUTPUT
            System.out.printf("%-10d %-15d %-15.2f %-15d %-15.2f%n",
                    n, addDuration, avgAddTime, remDuration, avgRemTime);
        }
    }
}
