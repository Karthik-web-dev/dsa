package tuf.step_4.binarySearch.bsonanswers;

import java.io.*;
import java.util.*;

public class NthRoot {
    static final boolean LOCAL = true;

    private static double multiply(double number, int n) {
        double ans = 1.0;
        for (int i = 1; i <= n; i++) {
            ans = ans * number;
        }
        return ans;
    }

    private static double nthroot_optimal(int n, int m) {
        double low = 1;
        double high = m;
        double eps = 1e-6;

        while((high - low) > eps) {
            double mid = low + (high - low)/2;
        
            if (multiply(mid, n) < m) {
                low = mid;
            } else {
                high = mid;
            }
        }
        return high;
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

        int n = sc.nextInt();
        int m = sc.nextInt();


        System.out.println(nthroot_optimal(n, m));

        sc.close();
    }
}

