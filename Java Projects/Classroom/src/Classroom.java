import java.util.Random;

public class Classroom {
    public static void main(String[] args) {
//1: ARRAY OF 10 STUDENT NAMES
        String[] students = {"Adam", "Badam", "Cadam", "Dadam", "Eadam", "Fadam", "Gadam", "Hadam", "Iadam", "Jadam"};

        Random random = new Random();
        ArrayBag bag = new ArrayBag(100);

//2: POPULATE BAG WITH 100 RANDOM NAMES
        for (int i = 0; i < 100; i++) {
            String name = students[random.nextInt(students.length)];
            bag.addNewEntry(name);
        }
        System.out.println(bag);

//3: MOST FREQUENT NAMES
        int maxCount = 0;
        for (String name : students) {
            int count = bag.getFrequencyOf(name);
            if (count > maxCount) {
                maxCount = count;
            }
        }
        System.out.println("Most frequent name(s):");
        for (String name : students) {
            int count = bag.getFrequencyOf(name);
            if (count == maxCount) {
                System.out.println(name + " (" + count + " times)");
            }
        }


//4: REMOVE MOST FREQUENT NAMES
        for (String name : students) {
            if (bag.getFrequencyOf(name) == maxCount) {
                while (bag.remove(name)) { //must be a while loop to keep removing names until all entries of a frequent name are removed
                }
            }
        }


//5: HOW MANY NAMES REMAIN + TABLE
        System.out.println("Number of remaining names: " + bag.getCurrentSize());
        for (String name : students) {
            int count = bag.getFrequencyOf(name);
            if (count > 0) {
                System.out.println(name + ": " + count);
            }
        }
    }}
