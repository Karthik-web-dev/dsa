package tuf.step_4.binarySearch.bson1D;

import java.io.*;
import java.util.*;

public class FirstAndLastOcc {
    static final boolean LOCAL = true;
    
    private static void FirstAndLastOcc_brute(ArrayList<Integer> arr, int target, int n) {
        int first = -1;
        int last = -1;
        for (int i = 0; i < n; i++) {
            if (arr.get(i) == target) {
                if (first == -1) first = i;
                last = i;
            }
        }
        System.out.println(first);
        System.out.println(last);
    }

    private static int LowerBound(ArrayList<Integer> arr, int target, int n) {
        int low = 0;
        int high = n - 1;
        int ans = n;
        while (low <= high) {
            int mid = (low + high)/2;
            if (arr.get(mid) >= target) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    private static int UpperBound(ArrayList<Integer> arr, int target, int n) {
        int low = 0;
        int high = n - 1;
        int ans = n;
        while (low <= high) {
            int mid = (low + high)/2;
            if (arr.get(mid) > target) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    private static int[] FirstAndLastOcc_optimal(ArrayList<Integer> arr, int target, int n) {
        int lb = LowerBound(arr, target, n);
        if ((lb == n) || (arr.get(lb) != target)) return new int[]{-1, -1};
        return new int[]{lb, UpperBound(arr, target, n) - 1};
    }

    private static int[] FirstAndLastOcc_optimal_scratch(ArrayList<Integer> arr, int target, int n) {
        //Finding the low
        int low = 0;
        int high = n - 1;
        int first = -1;
        while (low <= high) {
            int mid = (low + high)/2;
            if (arr.get(mid) == n) {
                first = mid;
                high = mid - 1;
            } else if (arr.get(mid) < n) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if(first == -1) return new int[]{-1, -1};

        //Finding the high
        low = 0;
        high = n - 1;
        int last = -1;
        while (low <= high) {
            int mid = (low + high)/2;
            if (arr.get(mid) == n) {
                last = mid;
                low = mid + 1;
            } else if (arr.get(mid) < n) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return new int[] {first, last};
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
        
        FirstAndLastOcc_brute(input, target, input.size());
        FirstAndLastOcc_optimal(input, target, input.size());
        FirstAndLastOcc_optimal_scratch(input, target, input.size());


        sc.close();
    }
}
/* brute approach :
 *  Time Complexity : O(N)
 *
 * Optimal approach :
 *  Use binary search since it's an sorted array.
 *  First occerence = Lower Bound     | 
 *  Last occuerence = Upper Bound - 1 |
 *  NOTE: The above LB and UB method works but with a twist that is: that number must be present in the array, if not we do this: 
 *      Suppose the array is 2 4 6 8 8 8 11 13 and the target is 14, so to check if 14 exists or not we'll do this:
 *
 *          FIX:(lb(14) == n) || arr[lb] != target [Here n is the hypothetical index since it's on index 8]
 *              If both the cases are false then we'll aslways find the first and last occuerence by lb and ub method.
 *
 * T.C = 2 x O(log2n)
 * S.C = O(1)
 *
 * */
