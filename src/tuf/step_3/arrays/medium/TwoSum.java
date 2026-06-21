package tuf.step_3.arrays.medium;

import java.io.*;
import java.util.*;

public class TwoSum {
    static final boolean LOCAL = true;

    private static boolean twosum_brute(ArrayList<Integer> arr, int target) {
        int n = arr.size();
        for(int i = 0; i < n; i++) {
            int num = arr.get(i);
            for (int j = i + 1; j < n; j++) {
                if (j + num == target && i != j) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean twosum_better(ArrayList<Integer> arr, int target) {
        int n = arr.size();
        HashMap<Integer, Integer> hash = new HashMap<>();

        for(int i = 0; i < n; i++) {
            if (hash.containsKey(target - arr.get(i))) {
               return true;
            }
            hash.put(arr.get(i), i);
        }
        return false;
    }

    private static boolean twosum_optimal(ArrayList<Integer> arr, int target) {
        int n = arr.size();
        int left = 0;
        int right = n - 1;

        while (left < right) {
            int sum = arr.get(left) + arr.get(right);
            if (sum == target) {
                return true;
            }
            else if (sum < target) {left++;}
            else {right--;}
        }
        return false;
    }

    public static void main(String[] args) throws Exception {
        if (LOCAL) {
            // Redirect input and output when running locally
            System.setIn(new FileInputStream("input.txt"));
            System.setOut(new PrintStream("output.txt"));
        }
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<Integer> input = new ArrayList<>();
        for (int y = 0; y < n; y++) {
            int number = sc.nextInt();
            input.add(number);
        }

        int target = sc.nextInt();

        boolean brute = twosum_brute(input, target);
        boolean better = twosum_better(input, target);
        boolean optimal = twosum_optimal(input, target);

        System.out.println(brute);
        System.out.println(better);
        System.out.println(optimal);
    }
}