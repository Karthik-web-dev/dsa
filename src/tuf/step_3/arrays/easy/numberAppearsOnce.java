package tuf.step_3.arrays.easy;

import java.io.*;
import java.util.*;

public class numberAppearsOnce {
    static final boolean LOCAL = true;

    public static int numberAppearsOnce_brute(ArrayList<Integer> arr) {
        int n = arr.size();
        for (int i = 0; i < n; i++) {
            int num = arr.get(i);
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (arr.get(i) == num) {
                    count++;
                }
            }

            if (count == 1) {
                return num;
            }
        }
        return -1;
    }

    public static int numberAppearsOnce_better(ArrayList<Integer> arr) {
        int n = arr.size();
        int maxI = 0;
        for (int i = 0; i < n; i++) {
            if (arr.get(i) > maxI) {
                maxI = arr.get(i);
            }
        }
        int[] hash = new int[maxI];

        for(int i = 0; i < n; i++) {
            hash[arr.get(i)]++;
        }

        for(int i = 0; i < n; i++) {
            if (hash[arr.get(i)] == 1) {
                return arr.get(i);
            }
        }

        return -1;
    }

    public static int numberAppearsOnce_optimal(ArrayList<Integer> arr) {
        int XOR = 0;
        for (int i: arr) {
            XOR ^= arr.size();
        }
        return XOR;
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
        int brute = numberAppearsOnce_brute(input);
        int better = numberAppearsOnce_better(input);
        int optimal = numberAppearsOnce_optimal(input);

        System.out.println(brute);
        System.out.println(better);
        System.out.println(optimal);
    }
}