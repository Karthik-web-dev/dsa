package tuf.step_3.arrays.easy;

import java.io.*;
import java.util.*;

public class Move0ToEnd {
    static final boolean LOCAL = true;

    public static void MoveZeroToEnd_brute(ArrayList<Integer> arr) {
        ArrayList<Integer> result = new ArrayList<>();

        for (Integer integer : arr) {
            if (integer != 0) {
                result.add(integer);
            }
        }

        for (Integer integer : arr) {
            if (integer == 0) {
                result.add(integer);
            }
        }

        for(int i = 0; i < arr.size(); i++) {
            arr.set(i, result.get(i));
        }
    }

    public static void MoveZeroToEnd_optimal(ArrayList<Integer> arr) {
        int j = Integer.MIN_VALUE;
        for(int i = 0; i < arr.size(); i++) { //O(x) x is first index where zero is found
            if(arr.get(i) == 0) {
                j = i;
                break;
            }
        }

        if(j == Integer.MIN_VALUE) {
            return;
        }

        for(int i = j+1; i < arr.size(); i++) {
            if(arr.get(i) != 0 ) {
                int temp = arr.get(i); //O(n-x) overall length where x moved.
                arr.set(i, arr.get(j));
                arr.set(j, temp);
                j++;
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

//        MoveZeroToEnd_brute(input);
        MoveZeroToEnd_optimal(input);

        for (int z = 0; z < n; z++) {
            System.out.println(input.get(z));
        }
    }
}