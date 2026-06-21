package tuf.step_2.sorting;

import java.io.*;
import java.util.*;

public class InsertionSort {
    static final boolean LOCAL = true;

    public static void insertionSort(ArrayList<Integer> nums, int n) {
        for(int i = 0; i <= n - 1; i++) {
            int j = i;
            while(j > 0 && nums.get(j - 1) > nums.get(j)) {
                int temp = nums.get(j - 1);
                nums.set(j - 1, nums.get(j));
                nums.set(j, temp);
                j--;
            }
        }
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

        insertionSort(input, n);

        for (int z = 0; z < n; z++) {
            System.out.println(input.get(z));
        }
    }
}