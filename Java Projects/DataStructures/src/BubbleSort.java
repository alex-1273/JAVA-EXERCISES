import java.util.Arrays;
import java.util.Random;

public class BubbleSort {

    public static void bubbleSort(int[] myArray) {
        int firstPos = 0;
        int lastPos = myArray.length - 1;
        int lastSwapPos, temp, numComparisons = 0, numSwaps = 0;

        while (firstPos < lastPos) {
            lastSwapPos = firstPos;
            for (int i= firstPos; i<= lastPos-1; i++) {
                //numComparisons++;
                if (myArray[i] > myArray[i+1]) {
                    //numSwaps++;
                    temp = myArray[i+1];
                    myArray[i+1] = myArray[i];
                    myArray[i] = temp;
                    lastSwapPos = i;
                }
            }
            lastPos = lastSwapPos;
        }
        //System.out.printf("I made %d comparisons and %d swaps", numComparisons, numSwaps);
    }
    public static void testBubbleSort() {
        int[] arr1 = { 5, 10, 9, 3, 54, 23, 1, 6, 32, 8 };
        System.out.println("\n" + Arrays.toString(arr1));
        bubbleSort(arr1);
        System.out.println("\n" + Arrays.toString(arr1));

        int[] arr2 = { 1, 3, 5, 6, 8, 9, 10, 23, 32, 54 };
        System.out.println("\n" + Arrays.toString(arr2));
        bubbleSort(arr2);
        System.out.println("\n" + Arrays.toString(arr2));

        int[] arr3 = { 54, 32, 23, 10, 9, 8, 6, 5, 3, 1 };
        System.out.println("\n" + Arrays.toString(arr3));
        bubbleSort(arr3);
        System.out.println("\n" + Arrays.toString(arr3));
    }

    public static void timeBubbleSort() {
        int[] arr;
        int[] arraySizes = {100, 100, 200, 400, 800, 1600, 3200, 6400};
        long[] times = new long[arraySizes.length];
        long startTime, arrayTime;

        for (int i = 0; i < arraySizes.length; i++) {

            startTime = System.nanoTime();
            arr = randomArray(arraySizes[i]);
            arrayTime = System.nanoTime() - startTime;

            startTime = System.nanoTime();
            for (int count = 0; count < 1000; count++) {
                arr = randomArray(arraySizes[i]);
                bubbleSort(arr);
            }
            times[i] = System.nanoTime() - startTime - (arrayTime * 1000);
        }
        System.out.printf("%15s %15s\n", "Array size", "Sort time");
        for (int i = 1; i< arraySizes.length; i++) {
            System.out.printf("%15d %15d \n", arraySizes[i], times[i]);
        }

    }
    private static int[] randomArray(int n) {
            Random random = new Random();
            int[] arr = new int[n];

            for (int i=0; i<n; i++) {
                arr[i] = random.nextInt(n);
            }
            return arr;
        }

    public static void main(String[] args) {
        //testBubbleSort();
        timeBubbleSort();
    }
}
