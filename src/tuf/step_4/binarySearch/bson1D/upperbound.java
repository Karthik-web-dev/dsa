package tuf.step_4.binarySearch.bson1D;

import java.io.*;
import java.util.*;

public class upperbound {
    static final boolean LOCAL = true;

    //Smallest Index such that arr[ind] > n -> Upperbound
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
    public static void main(String[] args) throws Exception {
        if (LOCAL) {
            System.setIn(new FileInputStream("input.txt"));
            System.setOut(new PrintStream("output.txt"));
        }
        Scanner sc = new Scanner(System.in);
        
        if (!sc.hasNextInt()) return;

        int target = sc.nextInt();
        int n = sc.nextInt();
        ArrayList<Integer> input = new ArrayList<>();
        
        for(int y = 0; y < n; y++) {
            if (sc.hasNextInt()) {
                input.add(sc.nextInt());
            }
        }

        int it = UpperBound(input, target, input.size());
        System.out.println(it);
        
        sc.close();
    }
}
/*
 * For C++ user:
 * lb = upper_bound(arr.begin(), arr.end(), n) -> Gives an iterator pointing to that index
 * // And in order to get the index : Subtract the beginner iterator.
 *
 * Time Complexity : O(log2n) (same as binary search)
 *
 * NOTE:
 * Upperbound is lowerbound with slight modification. It doesn't check for equality. So if we take the example of 
 * 3 5 8 15 19 and the target as 5. 
 * The lowerbound will be 5 and the upperbound will be 8. Quite simple.
 */
