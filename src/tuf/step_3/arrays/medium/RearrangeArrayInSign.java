package tuf.step_3.arrays.medium;

import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class RearrangeArrayInSign {
    static final boolean LOCAL = true;

    private static int[] rearrangeArray_brute(int[] nums) {
        int n = nums.length;

        ArrayList<Integer> positives = new ArrayList<>();
        ArrayList<Integer> negatives = new ArrayList<>();

        for(int num : nums) {
            if(num > 0) {
                positives.add(num);
            } else {
                negatives.add(num);
            }
        }

        int[] result = new int[n];
        for(int i = 0; i < n/2; i++) {
            result[(2*i)] = positives.get(i);
            result[(2*i)+1] = negatives.get(i);
        }
        return result;
    }

    private static ArrayList<Integer> rearrangeArray_optimal(int[] nums) {
        int n = nums.length;
        ArrayList<Integer> result = new ArrayList<>();
        int posIndex = 0; int negIndex = 1;
        for(int i = 0; i < n; i++) {
            if(nums[i] < 0) {
                result.set(negIndex, nums[i]);
                negIndex += 2;
            }
            else {
                result.set(posIndex, nums[i]);
                posIndex += 2;
            }
        }
        return result;
    }

    private static ArrayList<Integer> rearrangeArray_V2_optimal(int[] nums) {
        ArrayList<Integer> result = new ArrayList<>();


        return result;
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

        //function

        for (int z = 0; z < n; z++) {
            System.out.println(input.get(z));
        }
    }
}