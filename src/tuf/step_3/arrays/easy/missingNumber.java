package tuf.step_3.arrays.easy;

import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class missingNumber {
    static final boolean LOCAL = true;


    private static int missingNum_brute(ArrayList<Integer> arr) {
        for (int i = 1; i <= arr.size(); i++) {
            boolean found = false;
            for (int j = 0; j < arr.size(); j++) {
                if (arr.get(j) == i) {
                    found = true;
                    break;
                }
            }
            if (!found) return i;
        }
        return -1;
    }


    private static int missingNum_better(ArrayList<Integer> arr) {
        int n = arr.size();
        int[] hash = new int[n + 2];

        for(int i = 0; i < n; i++) {
            hash[arr.get(i)]++;
        }

        for(int i = 1; i <= n; i++) {
            if (hash[i] == 0) return i;
        }
        return -1;
    }

    private static int missingNum_optimal_sum(ArrayList<Integer> arr) {
        int sum = 0;
        int n = arr.size();

        for (int i = 0; i < n; i++) {
            sum += arr.get(i);
        }

        int sum_of_N = ((arr.get(n-1)) * (arr.get(n-1) + 1))/2; //n(n+1) / 2
        return (sum_of_N - sum);
    }

    private static int missingNumber_optimal_xor(ArrayList<Integer> arr) {
        /* int XOR1 = 0;
        for(int i = 0; i <= arr.size(); i++) {
            XOR1 = XOR1 ^ i;
        }

        int XOR2 = 0;
        for(int j = 0; j < arr.size(); j++) {
            XOR2 = XOR2 ^ j;
        } */ //------> This has O(2n) T.C, let's optimize now

        int XOR1 = 0; int XOR2 = 0;
        for(int i = 0; i < arr.size(); i++) {
            XOR2 = XOR2 ^ arr.get(i);
            XOR1 = XOR1 ^ (i + 1);
        }

        return (XOR1 ^ XOR2 ^ (arr.size()+1));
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

        int a = missingNum_brute(input);
        int b = missingNum_better(input);
        int c = missingNum_optimal_sum(input);
        int d = missingNumber_optimal_xor(input);

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);


        for (int z = 0; z < n; z++) {
//            System.out.println(input.get(z));
        }
    }
}
/*
* Brute Force Solution :
*   Do a linear search to check for the element that is missing and that is your answer
*   T.C: O(n^2), S.C: O(1)
*
* Better solution :
*   Declare an hash array of n+1 size (where n is the size of the original array)
*   Init all as zero, then iterate through the arr and in the hash array, change it to 1.
*   The missing element will be having hash value as 0 so that is your answer
*   T.C : O(2n), S.C: O(n) -> hash array
*
* This problem has two optimal solutions
* i) Optimal Solution using sum:
*   Subtracting the sum from the sum of first N natural numebrs will give you the missing number. SIMPLE
*   T.C: O(n), S.C: O(1)
*
* ii) Optimal Solution using XOR:
*
*
* */