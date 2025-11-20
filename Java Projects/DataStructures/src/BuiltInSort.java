import java.util.*;
import java.util.Collections;
import java.util.ArrayList;

public class BuiltInSort {

    public static void main(String[] args){

        /*
        Integer[] intArray = randomArrayIntObjects(10);
        System.out.println(Arrays.toString(intArray));
        Arrays.sort(intArray, Comparator.reverseOrder());
        System.out.println(Arrays.toString(intArray));

        String[] strArray = { "Python", "Java", "C++", "PHP", "JavaScript", "Kotlin", "Swift" };
        System.out.println("Before: " + Arrays.toString(strArray));
        Arrays.sort(strArray, Comparator.reverseOrder());
        System.out.println("After: " + Arrays.toString(strArray));
        */
        /*
        LinkedList<Integer> myList = new LinkedList<Integer>();
        Integer[] listInts = randomArrayIntObjects(10);
        for (Integer number : listInts) {
            myList.add(number);
        }
        System.out.println("Before: " + myList);
        Collections.sort(myList, Comparator.reverseOrder());
        System.out.println("After: " + myList);

        ArrayList<Integer> myList2 = new ArrayList<Integer>();
        Integer[] listInts2 = randomArrayIntObjects(10);
        for (Integer number : listInts2) {
            myList2.add(number);
        }
        System.out.println("Before: " + myList2);
        Collections.sort(myList2, Comparator.reverseOrder());
        System.out.println("After: " + myList2);
        */

        ArrayList<Person> people = new ArrayList<Person>();
        people.add(new Person("Alan 1", 57));
        people.add(new Person("Alan 2", 6));
        people.add(new Person("Alan 3", 75));
        people.add(new Person("Alan 4", 23));
        people.add(new Person("Alan 5", 10));
        System.out.println("Before: " + people);
        //Collections.sort(people);
        //System.out.println("After: " + people);
        Collections.sort(people, Person.ageComparator);
        System.out.println("By age: " + people);
        Collections.sort(people, Person.nameComparator);
        System.out.println("By name: " + people);
    }

    private static int[] randomArray(int n) {
        Random random = new Random();
        int[] arr = new int[n];

        for (int i = 0; i< n; i++) {
            arr[i] = random.nextInt();
        }
        return arr;
    }


    private static Integer[] randomArrayIntObjects(int n) {
        Random random = new Random();
        Integer[] arr = new Integer[n];

        for (int i = 0; i< n; i++) {
            arr[i] = (Integer) random.nextInt();
        }
        return arr;
    }
}
