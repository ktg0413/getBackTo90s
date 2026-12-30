package MyHeapSort;

import java.util.Arrays;

// Taegyun Kim
public class Main {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");

        // initialize array
        int[] arr = {12, 11, 13, 5, 6, 7};

        // sort array
        HeapSort heap = new HeapSort();
        heap.sort(arr);

        // print sorted array
        System.out.println(Arrays.toString(arr));
    }
}
