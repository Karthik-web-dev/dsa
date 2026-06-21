package tuf.step_3.arrays.easy;

import java.io.*;
import java.util.*;

public class LinearSearch {
    static final boolean LOCAL = true;

    public static int linearSearch(ArrayList<Integer> arr, int q) {
        for(int i = 0; i < arr.size(); i++) {
            if(arr.get(i) == q) {
                return i;
            }
        }
        return -1;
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
        int q = sc.nextInt();
        int index = linearSearch(input, q);
        System.out.println(index);
    }
}