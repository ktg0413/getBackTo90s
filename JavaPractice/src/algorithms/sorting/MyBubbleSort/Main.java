package MyBubbleSort;

import java.util.Random;
import java.time.LocalTime;
// Taegyun Kim
public class Main {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");
        LocalTime now = LocalTime.now();

        int seed = now.getSecond();
        Random rand = new Random(seed);

        int[] arr = new int[100];

        for(int i = 0; i < 100; i++){
            arr[i] = rand.nextInt();
        }
        boolean swap = false;
        do {
            swap = false;
            for(int i = 0; i < (arr.length - 1); i++){
                // int switch
                if(arr[i] > arr[i+1]){
                    arr[i] -= arr[i+1];
                    arr[i+1] += arr[i];
                    arr[i] = arr[i+1] - arr[i];
                    swap = true;
                 }
            }
        } while(swap);

        for(int i = 0; i < 100; i++){
            System.out.println(arr[i]);
        }
    }
}
