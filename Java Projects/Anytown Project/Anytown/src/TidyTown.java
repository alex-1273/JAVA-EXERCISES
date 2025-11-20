import java.util.LinkedList;
import java.util.Scanner;

public class TidyTown {
    public static void main(String[] args) {
        LinkedList<String> volunteers = new LinkedList<>();
        Scanner input = new Scanner(System.in);

        System.out.println("Enter volunteer in the format 'Surname, Firstname' or 'xxx' to finish.");

        while (true) {
            System.out.print("Enter name: ");
            String name = input.nextLine().trim();

            if (name.equalsIgnoreCase("xxx")) {
                break;
            }

            //finds the correct position to insert the name by incrementing the counter by 1 for each name that the entry is alphabetically larger than. inserts the name after reaching a name that the entry is alphabetically smaller than
            int insertCounter = 0;
            while (insertCounter < volunteers.size() && name.compareToIgnoreCase(volunteers.get(insertCounter)) > 0) {
                insertCounter++;
            }

            //inserts at the correct position based on how much the counter was incremented
            volunteers.add(insertCounter, name);
        }

        //display
        System.out.println("\nVolunteers in alphabetical order:");
        int i = 1;
        for (String volunteer : volunteers) {
            System.out.println(i++ + ": " + volunteer);
        }

        input.close();
    }
}

/*
FIRST VERSION WITH SORT FUNCTION AT END
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class TidyTown {
    public static void main(String[] args) {
        ArrayList<String> volunteers = new ArrayList<>();
        Scanner input = new Scanner(System.in);

        System.out.println("Enter volunteer in the format 'Surname, Firstname' or 'xxx' to finish.");
        while (true) {
            System.out.print("Enter name: ");
            String name = input.nextLine().trim();
            if (name.equalsIgnoreCase("xxx")) {
                break;
            }
            volunteers.add(name);
        }

        //sort alphabetically
        Collections.sort(volunteers);

        //display
        System.out.println("\nVolunteers in alphabetical order:");
        int i = 1;
        for (String volunteer : volunteers) {
            System.out.println(i++ + ": " + volunteer);
        }

        input.close();
    }
}
*/
