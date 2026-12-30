package MyQuickSort;

import java.util.Arrays;

// Taegyun Kim
public class Main {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");

        // initialize array
        int[] arr = {12, 11, 13, 5, 6, 7};

        // print array before sorting
        System.out.println(Arrays.toString(arr));

        // sort array
        QuickSort quick = new QuickSort();
        quick.sort(arr, 0, arr.length - 1);

        // print sorted array
        System.out.println(Arrays.toString(arr));
    }
}