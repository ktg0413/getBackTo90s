package MyHeapSort;

public class HeapSort {
    private int heapSize;

    public void sort(int[] arr) {
        heapSize = arr.length - 1;

        // build initial max heap
        for (int i = heapSize / 2; i >= 0; i--) {
            heapify(arr, i);
        }

        // take the largest value from the heap
        for (int i = heapSize; i > 0; i--) {
            // swap the first value with the last value
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            // reduce the size of heap
            heapSize--;

            // reconstruct the heap
            heapify(arr, 0);
        }
    }

    private void heapify(int[] arr, int i) {
        // get left and right child index
        int left = i * 2 + 1;
        int right = i * 2 + 2;
        int largest = i;

        // check if left child is larger
        if (left <= heapSize && arr[left] > arr[largest]) {
            largest = left;
        }

        // check if right child is larger
        if (right <= heapSize && arr[right] > arr[largest]) {
            largest = right;
        }

        // swap if the current value is not the largest
        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            // check the heap again from the swapped position
            heapify(arr, largest);
        }
    }
}