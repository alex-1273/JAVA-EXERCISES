import java.util.Arrays;
import java.util.Random;

public class MergeSort {

    public static void mergeSort(int[] arr) {
        mergeSort(arr, 0, arr.length - 1);
    }

    public static void mergeSort(int[] arr, int first, int last) {
        if (first < last) {
            int mid = (first + last) / 2;
            mergeSort(arr, first, mid);
            mergeSort(arr, mid + 1, last);
            merge(arr, first, mid, last);
        }
    }

    private static void merge(int[] arr, int first, int mid, int last) {
        int[] temp = new int[arr.length];
        int pos1 = first, pos2 = mid + 1;
        int index = first;

        while (pos1 <= mid && pos2 <= last) {
            if (arr[pos1] <= arr[pos2]) temp[index++] = arr[pos1++];
            else temp[index++] = arr[pos2++];
        }
        while (pos1 <= mid) temp[index++] = arr[pos1++];
        while (pos2 <= last) temp[index++] = arr[pos2++];

        for (int i = first; i <= last; i++) {
            arr[i] = temp[i];
        }
    }

    public static void testMergeSort() {
        int[] arr1 = {5, 10, 9, 3, 54, 23, 1, 6, 32, 8};
        System.out.println("\n" + Arrays.toString(arr1));
        mergeSort(arr1);
        System.out.println(Arrays.toString(arr1));

        int[] arr2 = {1, 3, 5, 6, 8, 9, 10, 23, 32, 54};
        System.out.println("\n" + Arrays.toString(arr2));
        mergeSort(arr2);
        System.out.println(Arrays.toString(arr2));

        int[] arr3 = {54, 32, 23, 10, 9, 8, 6, 5, 3, 1};
        System.out.println("\n" + Arrays.toString(arr3));
        mergeSort(arr3);
        System.out.println(Arrays.toString(arr3));
    }

    private static int[] randomArray(int n) {
        Random random = new Random();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = random.nextInt(n);
        }
        return arr;
    }

    public static void timeMergeSort() {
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
                mergeSort(arr);
            }
            times[i] = System.nanoTime() - startTime - (arrayTime * 1000);
        }

        System.out.printf("%15s %15s\n", "Array size", "Sort time");
        for (int i = 1; i < arraySizes.length; i++) {
            System.out.printf("%15d %15d \n", arraySizes[i], times[i]);
        }
    }

    public static void main(String[] args) {
        // testMergeSort();
        timeMergeSort();
    }
}
