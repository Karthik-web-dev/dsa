package tuf.step_4.binarySearch.bsonanswers;

import java.io.*;
import java.util.*;

public class PaintersPartition {
    static final boolean LOCAL = true;

    private static boolean isPossible(ArrayList<Integer> arr, int limit, int painters) {
        int painterId = 1;
        int work = 0;
        for (int num : arr) {
            if (work + num > limit) {
                painterId++;
                work = num;
            } else {
                work += num;
            }
        }
        return (painterId <= painters);
    }

    private static int paintersPartition(ArrayList<Integer> arr, int k) {
        int low = Integer.MIN_VALUE, high = 0;
        for (int num : arr) {
            low = Math.max(low, num);
            high += num;
        }

        while (low <= high) {
            int mid = low + (high - low)/2;
            if (isPossible(arr, mid, k)) {
                high = mid - 1;
            } else {
                low = mid + 1;
            } 
        }
        return low;
    }

    public static void main(String[] args) throws Exception {
        if (LOCAL) {
            System.setIn(new FileInputStream("input.txt"));
            System.setOut(new PrintStream("output.txt"));
        }
        Scanner sc = new Scanner(System.in);
        
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }
        int k = sc.nextInt();
        int n = sc.nextInt();
        ArrayList<Integer> input = new ArrayList<>();
        
        for(int y = 0; y < n; y++) {
            if (sc.hasNextInt()) {
                input.add(sc.nextInt());
            }
        }

        System.out.println(paintersPartition(input, k));

        sc.close();
    }
}

