package tuf.step_3.arrays.medium;

import java.io.*;
import java.util.*;

public class LongestConsecutiveSeq {
    static final boolean LOCAL = true;

    public static int longestConsecutiveSeq_brute(ArrayList<Integer> arr) {
        int n = arr.size();
        int count = 0;
        int x = 0;

        for (int i = 0; i < n; i++) {
            x = arr.get(i);
            count = 1;

            while (arr.contains(x)) {
                x = x + 1;
                count = count + 1;
            }
        }

        return count;
    }

    public static int longestConsecutiveSeq_better(ArrayList<Integer> arr) {
        int n = arr.size();
        int lastSmaller = Integer.MIN_VALUE;
        int longest = 1;
        int countCurrent = 0;

        Collections.sort(arr);

        for (int i = 0; i < n; i++) {
            if (arr.get(i) - 1 == lastSmaller) {
                countCurrent += 1;
                lastSmaller = arr.get(i);
            } else if (arr.get(i) != lastSmaller) {
                countCurrent = 1;
                lastSmaller = arr.get(i);
            }
            longest = Integer.max(longest, countCurrent);
        }
        return longest;
    }

    public static int longestConsecutiveSeq_optimal(ArrayList<Integer> arr) {
        int n = arr.size();
    }

    public static void main(String[] args) throws Exception {
        if (LOCAL) {
            System.setIn(new FileInputStream("input.txt"));
            System.setOut(new PrintStream("output.txt"));
        }
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt())
            return;
        int n = sc.nextInt();
        ArrayList<Integer> input = new ArrayList<>();

        for (int y = 0; y < n; y++) {
            if (sc.hasNextInt()) {
                input.add(sc.nextInt());
            }
        }

        for (int z = 0; z < input.size(); z++) {
            System.out.println(input.get(z));
        }

        sc.close();
    }
}
