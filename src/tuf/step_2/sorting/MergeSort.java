package tuf.step_2.sorting;

import java.io.*;
import java.util.*;

public class MergeSort {
    static final boolean LOCAL = true;

    private static void merge(ArrayList<Integer> nums, int low, int mid, int high) {
        ArrayList<Integer> temp = new ArrayList<>();
        int left = low;
        int right = mid+1;
        while(left <= mid && right <= high) {
            if(nums.get(left) <= nums.get(right)) {
                temp.add(nums.get(left));
                left++;
            } else {
                temp.add(nums.get(right));
                right++;
            }
        }

        while(left <= mid) {
            temp.add(nums.get(left));
            left++;
        }
        while(right <= high) {
            temp.add(nums.get(right));
            right++;
        }
        for(int i = low; i <= high; i++) {
            nums.set(i, temp.get(i - low));
        }
    }

    public static void mergeSort(ArrayList<Integer> nums, int low, int high) {
        if(low >= high) return;
        int mid = (low + high)/2;
        mergeSort(nums, low, mid);
        mergeSort(nums, mid+1, high);
        merge(nums, low, mid, high);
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

        mergeSort(input, 0, n-1);

        for (int z = 0; z < n; z++) {
            System.out.println(input.get(z));
        }
    }
}