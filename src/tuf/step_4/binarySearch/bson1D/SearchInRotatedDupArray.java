package tuf.step_4.binarySearch.bson1D;

import java.io.*;
import java.util.*;

public class SearchInRotatedSortedArr {
    static final boolean LOCAL = true;

    private static bool SearchInRotated(ArrayList<Integer> arr, int target, int n) {
        int low = 0;
        int high = n - 1;

        while(low <= high) {
            int mid = (low + high)/2;
            
            if(arr.get(mid) == target) return true;
            if(arr.get(low) == arr.get(mid) && arr.get(mid) == arr.get(high)){
                low = low - 1;
                high = high - 1;
                continue;
            }

            //the left side is sorted
            if (arr.get(low) <= arr.get(mid)) {
                if (target >= arr.get(low) && target <= arr.get(mid)) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
            else {
                if (target >= arr.get(mid) && target <= arr.get(high)) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        return false;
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

        
        int idk = SearchInRotated(input, target, n);
        System.out.println(idk);
        sc.close();
    }
}
/*
 * Brute Force : Use linear search with O(N)
 * Optimal Solution :
 *      Since it's virtually sorted, we will use binary search to check it out
        T.C = O(log2n)
 * */

