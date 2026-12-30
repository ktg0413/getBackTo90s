package MyQuickSort;

public class QuickSort {
    public void sort(int[] arr, int lo, int hi) {
        // check if we need to sort
        if (lo >= hi || lo < 0) {
            return;
        }

        // get pivot index after partitioning
        int p = partition(arr, lo, hi);

        // sort left and right side of pivot
        sort(arr, lo, p - 1);
        sort(arr, p + 1, hi);
    }

    private int partition(int[] arr, int lo, int hi) {
        // use the last value as pivot
        int pv = arr[hi];
        int i = lo - 1;

        // move smaller values to the left side
        for (int j = lo; j < hi; j++) {
            if (arr[j] <= pv) {
                i++;
                swap(arr, i, j);
            }
        }

        // move pivot to the correct position
        i++;
        swap(arr, i, hi);

        // return pivot index
        return i;
    }

    private void swap(int[] arr, int i, int j) {
        // swap two values
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}