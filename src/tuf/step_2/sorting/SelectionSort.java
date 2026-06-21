package tuf.step_2.sorting;

import java.io.FileInputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Scanner;

public class SelectionSort {
    static final boolean LOCAL = true;

    public static void selectionSort(ArrayList<Integer> nums, int n) {
            for(int j= 0; j < n - 1; j++) {
                int minimumIdx = j;
                for(int k = j + 1; k < n; k++) {
                    if(nums.get(minimumIdx) > nums.get(k)) {
                        minimumIdx = k;
                    }
                }

                int temp = nums.get(minimumIdx);
                nums.set(minimumIdx, nums.get(j));
                nums.set(j, temp);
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
        for(int i = 0; i < n; i++) {
            int number = sc.nextInt();
            input.add(number);
        }

        selectionSort(input, n);

        for(int z = 0; z < n; z++) {
            System.out.print(input.get(z) + "\n");
        }
    }
}
