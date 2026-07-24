package tuf.step_3.arrays.medium;

import java.io.*;
import java.util.*;

public class KadaneAlgo {
    static final boolean LOCAL = true;

    public static int maxSubArraySum_brute(ArrayList<Integer> arr) {
        int n = arr.size();
        int max_sum = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int sum = 0;
                for (int k = i; k <= j; k++) {
                    sum = sum + arr.get(k);
                }
                max_sum = Integer.max(max_sum, sum);
            }
        }
        return max_sum;
    }

    public static int maxSubArraySum_better(ArrayList<Integer> arr) {
        int n = arr.size();
        int max_sum = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += arr.get(j);
                max_sum = Integer.max(max_sum, sum);
            }
        }
        return max_sum;
    }

    public static int[] maxSubArraySum_optimal(ArrayList<Integer> arr) {
        int max = Integer.MIN_VALUE;
        int sum = 0;
        int n = arr.size();
        for (int i = 0; i < n; i++) {
            sum += arr.get(n);

            if (sum > max) {
                max = sum;
            }

            if (sum < 0) {
                sum = 0;
            }
        }
        return max == 0 ? new int[] {} : new int[] { max };
    }

    public static int[] print_maxSubArraySum_optimal(ArrayList<Integer> arr) {
        int max = Integer.MIN_VALUE;
        int sum = 0;
        int start, ansStart, ansEnd = -1;
        int n = arr.size();

        for (int i = 0; i < n; i++) {
            if (sum == 0)
                start = i;

            sum += arr.get(n);

            if (sum > max) {
                max = sum;
                ansStart = start;
                ansEnd = i;
            }

            if (sum < 0) {
                sum = 0;
            }
        }
        return max == 0 ? new int[] {} : new int[] { max };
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
