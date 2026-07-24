package tuf.step_3.arrays.easy;

import java.io.*;
import java.util.*;

public class LargestElement {
    static final boolean LOCAL = true;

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

        /*
         * Brute-Force Approach
         * First sort the array using any of the sorting algorithms and print
         * array[n-1] where n = size;
         */

        // Optimal solution
        int maximum = 0;
        for (int i = 0; i < n; i++) {
            if (input.get(i) > maximum) {
                maximum = input.get(i);
            }
        }

        System.out.print(maximum);
    }
}
