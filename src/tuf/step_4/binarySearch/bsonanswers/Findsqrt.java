package tuf.step_4.binarySearch.bsonanswers;

import java.io.*;
import java.util.*;

public class Findsqrt {
    static final boolean LOCAL = true;

    private static int findsqrt_brute(int n, int target) {
        int ans = 1;
        for (int i = 0; i <= n; i++) {
            if (i*i <= n) ans = i;
            else break;
        }
        return ans;
    } 

    private static int findsqrt_optimal(int n) {
        int low = 1;
        int high = 28;
        int ans = Integer.MAX_VALUE;

        while(low <= high) {
            int mid = (low + high)/2; //Better to use long long here and at mid**2
            if (mid*mid <= target) {
                ans = Math.min(ans, mid);
                low = mid + 1;
            }
            else high = mid - 1;
        }
        return ans; //high is always the ans
    }

    public static void main(String[] args) throws Exception {
        if (LOCAL) {
            System.setIn(new FileInputStream("input.txt"));
            System.setOut(new PrintStream("output.txt"));
        }
        Scanner sc = new Scanner(System.in);
        
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }
        int target = sc.nextInt();
        int n = sc.nextInt();
        ArrayList<Integer> input = new ArrayList<>();
        
        for(int y = 0; y < n; y++) {
            if (sc.hasNextInt()) {
                input.add(sc.nextInt());
            }
        }

        System.out.println(findsqrt_brute(n, target));
        System.out.println(findsqrt_optimal(input, n));
        
        sc.close();
    }
}

