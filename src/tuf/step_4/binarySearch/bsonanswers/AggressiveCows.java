package tuf.step_4.binarySearch.bsonanswers;

import java.io.*;
import java.util.*;

public class AggressiveCows {
    static final boolean LOCAL = true;

    private static int max_min(ArrayList<Integer> nums) {
        int maxElement = 0;
        int minElement = 0;
        for (int i = 0; i < nums.size(); i++) {
            if (nums.get(i) > maxElement) maxElement = nums.get(i);
            if (nums.get(i) < minElement) minElement = nums.get(i);
        }
        return (maxElement - minElement);
    }

    private static boolean canWePlace(ArrayList<Integer> nums, int dist, int cows) {
        int cntCows = 1;
        int last = nums.get(0);
        for (int i = 1; i < nums.length; i++) {
            if (nums.get(i) - last >= dist) {
                cntCows += 1;
                last = arr.get(i);
            }
            if (cntCows >= cows) return true;
        }
        return false;
    }

    private static int aggressiveCows(ArrayList<Integer> nums, int cows) {
        //Sort the array before doing this
        int low = 1;
        int high = (max_min(nums));
        while (low <= high) {
            int mid = low + (high - low)/2;
            if (canWePlace(nums, mid, cows)) {
                low = mid + 1;
            } else high = mid - 1;
        }
        return high;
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
        int cows = sc.nextInt();
        int n = sc.nextInt();
        ArrayList<Integer> input = new ArrayList<>();
        
        for(int y = 0; y < n; y++) {
            if (sc.hasNextInt()) {
                input.add(sc.nextInt());
            }
        } 
        
        System.out.println(aggressiveCows(input, cows));

        sc.close();
    }
}

