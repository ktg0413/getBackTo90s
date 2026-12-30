package SelectionSortPrac;

import java.util.Random;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Taegyun Kim
        System.out.println("Taegyun Kim");

        Main obj = new Main();

        // random number gen
        // seed using time
        long seed = System.currentTimeMillis();
        Random rand = new Random(seed);

        // initial array
        long[] arr = new long[20];

        // set first value
        // so that match the value with linked list
        long first = (rand.nextLong() & Long.MAX_VALUE) % 10_000_000L;
        arr[0] = first;

        // initial linked list
        LinkedList head = new LinkedList(first);

        // put values into arr and linked list
        // start from 1 because there is already 0th value
        for (int i = 1; i < arr.length; i++) {
            long num = rand.nextLong();
            arr[i] = num;
            head.addNode(new LinkedList(num));
        }

        // count winner
        long arrWin = 0;
        long listWin = 0;
        long timeArrAvg = 0;
        long timeListAvg = 0;

        // for median
        long[] arrTimes = new long[1000];
        long[] listTimes = new long[1000];

        // time compare
        for (int i = 0; i < 1000; i++) {
            // create unsorted array and linked list
            long[] arrCopy = arr.clone();

            LinkedList listCopy = new LinkedList(head.getValue());
            LinkedList current = head.getNext();

            while (current != null) {
                listCopy.addNode(new LinkedList(current.getValue()));
                current = current.getNext();
            }

            // time for arr
            long startSortArr = System.nanoTime();
            obj.sortArr(arrCopy);
            long endSortArr = System.nanoTime();

            // time for list
            long startSortList = System.nanoTime();
            obj.sortLinked(listCopy);
            long endSortList = System.nanoTime();

            long timeArr = endSortArr - startSortArr;
            long timeList = endSortList - startSortList;

            timeArrAvg += timeArr;
            timeListAvg += timeList;

            // store time for median
            arrTimes[i] = timeArr;
            listTimes[i] = timeList;

            // smaller time mean faster
            if (timeList > timeArr) {
                arrWin++;
            } else if (timeList < timeArr) {
                listWin++;
            } else {
                continue;
            }
        }

        // calculate median
        Arrays.sort(arrTimes);
        Arrays.sort(listTimes);

        double medianArr = arrTimes[499] / 2.0 + arrTimes[500] / 2.0;
        double medianList = listTimes[499] / 2.0 + listTimes[500] / 2.0;

        System.out.println("Linked list result");
        LinkedList resultList = obj.sortLinked(head);
        obj.printLinked(resultList);

        System.out.println("array result");
        long[] resultArr = obj.sortArr(arr.clone());
        obj.printArr(resultArr);
        System.out.println();

        timeListAvg /= 1000.0;
        timeArrAvg /= 1000.0;

        System.out.println("Most winner");

        if (arrWin > listWin) {
            System.out.println("Array win");
        } else if (arrWin < listWin) {
            System.out.println("Linked list win");
        } else {
            System.out.println("same");
        }

        System.out.println();

        System.out.println("Avg time for Arr: " + timeArrAvg + "ns");
        System.out.println("Avg time for Linked list: " + timeListAvg + "ns");

        System.out.println();
        System.out.println("Array median: " + medianArr + " ns");
        System.out.println("LinkedList median: " + medianList + " ns");
    }

    // Selection Sort function

    // sorting array
    public long[] sortArr(long[] arr) {
        // comparing
        for (int i = 0; i < arr.length - 1; i++) {
            // set min index to i th position
            int min = i;

            for (int j = i + 1; j < arr.length; j++) {
                // find smallest value index
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }

            // switch values after finding smallest value
            if (min != i) {
                long temp = arr[i];
                arr[i] = arr[min];
                arr[min] = temp;
            }
        }

        return arr;
    }

    // sorting Linked list
    public LinkedList sortLinked(LinkedList head) {
        LinkedList current = head;

        // comparing
        while (current != null && current.hasNext()) {
            LinkedList min = current;
            LinkedList next = current.getNext();

            while (next != null) {
                // find smallest value node
                if (next.getValue() < min.getValue()) {
                    min = next;
                }

                next = next.getNext(); // node++
            }

            // switch values after finding smallest value
            if (min != current) {
                long temp = current.getValue();
                current.setValue(min.getValue());
                min.setValue(temp);
            }

            current = current.getNext(); // node++
        }

        return head;
    }

    // print array
    public void printArr(long[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // print linked list
    public void printLinked(LinkedList head) {
        LinkedList current = head;

        while (current != null) {
            System.out.print(current.getValue() + " ");
            current = current.getNext();
        }
        System.out.println();
    }
}