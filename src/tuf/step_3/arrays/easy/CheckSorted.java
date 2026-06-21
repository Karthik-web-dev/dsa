package tuf.step_3.arrays.easy;

import java.io.*;
import java.util.*;

public class CheckSorted {
    static final boolean LOCAL = true;

    private static boolean checkSorted(ArrayList<Integer> nums) {
        for(int i = 0; i < nums.size() - 1; i++) {
            if(nums.get(i+1) < nums.get(i)) {
                return false;
            }
        }
        return true;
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

        boolean result = checkSorted(input);

        System.out.print(result);
    }
}
