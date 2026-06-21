package tuf.step_4.binarySearch.bsonanswers;

import java.io.*;
import java.util.*;

public class MinDaysToMakeMBouquets {
    static final boolean LOCAL = true;

    private static int[] min_max_element(ArrayList<Integer> arr) {
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for(int i = 0; i < arr.size(); i++) {
            if (arr.get(i) >= max) {
                max = arr.get(i);
            }
            if (arr.get(i) <= min) {
                min = arr.get(i);
            }
        }

        return new int[]{min, max};
    }

    private static boolean isThisDayPossible(ArrayList<Integer> arr, int day, int m, int k) {
        int count = 0;
        int numberOfBouqets = 0;
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i) <= day) count++;
            else {
                numberOfBouqets += (count / k);
                count = 0;
            }
        }
        numberOfBouqets += (count/k);
        return (numberOfBouqets >= m);
    }

    private static int daysForBouquets(ArrayList<Integer> arr, int m, int k) {
        int ans = -1;
        if (m * k > arr.size()) return ans; //impossible case

        int[] min_max = min_max_element(arr);
        int low = min_max[0];
        int high = min_max[1];

        while(low <= high) {
            int mid = low + (high - low)/2;
            boolean isPossible = isThisDayPossible(arr, mid, m, k);
                        
            if (isPossible) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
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

        int m = sc.nextInt();
        int k = sc.nextInt();
        int n = sc.nextInt();
        ArrayList<Integer> input = new ArrayList<>();
        
        for(int y = 0; y < n; y++) {
            if (sc.hasNextInt()) {
                input.add(sc.nextInt());
            }
        }

        System.out.println(daysForBouquets(input, m, k));        
        sc.close();
    }
}
//TODO:
