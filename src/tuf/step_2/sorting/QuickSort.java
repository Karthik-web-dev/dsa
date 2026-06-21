package tuf.step_2.sorting;

import java.io.*;
import java.util.*;

public class QuickSort {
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

        //function

        for (int z = 0; z < n; z++) {
            System.out.println(input.get(z));
        }
    }
}