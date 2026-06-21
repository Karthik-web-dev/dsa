package tuf.step_4.binarySearch.bson1D;

import java.io.*;
import java.util.*;


//NOTE Same code for search and insert position problem. TOO EASY!
public class lowerbound {
    static final boolean LOCAL = true;

    //Smallest Index such that arr[ind] >= n -> Lowerbound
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

        int it = LowerBound(input, target, input.size());
        System.out.println(it);
        
        sc.close();
    }
}
/*
 * FIX:
 * For C++ user:
 * lb = lower_bound(arr.begin(), arr.end(), n) -> Gives an iterator pointing to that index
 * // And in order to get the index : Subtract the beginner iterator.
 * Time Complexity : O(log2n) (same as binary search)
 *
 * NOTE:
 * Lowerbound is just BS with a slight modification, it is the Smallest Index such that arr[ind] >= target. So even if we don't have the
 * target in this array, we will have something closer to it. Like for example:
 * We have an array: 3 5 8 15 19 and the target is 9. Then the lowerbound is 3 which is the index 15. 15 is the smallest index that is 
 * greater than 9.
 * */
