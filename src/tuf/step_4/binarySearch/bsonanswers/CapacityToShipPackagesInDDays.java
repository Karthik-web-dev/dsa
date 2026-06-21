package tuf.step_4.binarySearch.bsonanswers;

import java.io.*;
import java.util.*;

public class CapacityToShipPackagesInDDays {
    static final boolean LOCAL = true;

    private static int[] max_sum(ArrayList<Integer> nums) {
        int sum = 0;
        int max_element = Integer.MIN_VALUE;
        for (int i = 0; i < nums.size(); i++) {
            if (nums.get(i) > max_element) max_element = nums.get(i);
            sum += nums.get(i);
        }
        return new int[]{max_element, sum};
    }

    private static int reqDays(ArrayList<Integer> nums, int capacity, int day) {
        int daysPassed = 1;
        int load = 0;
        for (int i = 0; i < nums.size(); i++) {
            if (load + nums.get(i) > capacity) {
                daysPassed++;
                load = nums.get(i);
            } else {
                load += nums.get(i);
            }
        }
        System.out.println(daysPassed);
        return (daysPassed);
    }

    private static int capToShipInDDays(ArrayList<Integer> nums, int d) {
        int ans = -1;
        int[] max_and_sum = max_sum(nums);
        int low = max_and_sum[0];
        int high = max_and_sum[1];
        while(low <= high) {
            int mid = low + (high - low)/2;
            boolean condition = reqDays(nums, mid, d) <= d;
            // System.out.println(condition);
            System.out.println(mid);
            if (condition) {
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
        int days = sc.nextInt();
        int n = sc.nextInt();
        ArrayList<Integer> input = new ArrayList<>();
        for(int y = 0; y < n; y++) {
            if (sc.hasNextInt()) {
                input.add(sc.nextInt());
            }
        }

        System.out.println(capToShipInDDays(input, days));

        sc.close();
    }
}

