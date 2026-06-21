package tuf.step_4.binarySearch.bsonanswers;

import java.io.*;
import java.util.*;

public class FindSmallestDivisor {
    static final boolean LOCAL = true;

    private static int reqDiv(ArrayList<Integer> arr, int divisor) {
        int totalDiv = 0;
        for (int i = 0; i < arr.size(); i++) {
            totalDiv += Math.ceil((double)arr.get(i)/(double)divisor);
        }
        return totalDiv;
    }

    private static int max_element(ArrayList<Integer> arr) {
        int max = 0;
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i) >= max) {
                max = arr.get(i);
            }
        }
        return max;
    }

    private static int findSmallestDivisorGivenAThreshold(ArrayList<Integer> arr, int h) {
        int low = 1;
        int high = max_element(arr);
        while (low <= high) {
            int mid = low + (high - low)/2;
            if (reqDiv(arr, mid) <= h) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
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
        int threshold = sc.nextInt();
        int n = sc.nextInt();
        ArrayList<Integer> input = new ArrayList<>();
        
        for(int y = 0; y < n; y++) {
            if (sc.hasNextInt()) {
                input.add(sc.nextInt());
            }
        }

        

        System.out.println(findSmallestDivisorGivenAThreshold(input, threshold));        
        sc.close();
    }
}

