package tuf.step_4.binarySearch.bson1D;

import java.io.*;
import java.util.*;

public class MinimumInRotatedArr {
    static final boolean LOCAL = true;

    private static int minimumInRotatedSortedArray(ArrayList<Integer> arr, int n) {
        int low = 0;
        int high = n - 1;
        int ans = Integer.MAX_VALUE;

        while(low <= high) {
            /*NOTE:
             * Search space is always sorted
             * then always arr[low] will be smaller in that search space
             *FIX:
             * if(arr.get(low) <= arr.get(high)) {
             *      ans = Math.min(ans, arr.get(low));
             *      break;
             * }
             */
            

            int mid = (low + high)/2;
            if (arr.get(low) <= arr.get(mid)) {
                ans = Math.min(arr.get(low), ans);
                low = mid + 1;
            } else {
                ans = Math.min(arr.get(mid), ans);
                high = mid - 1;
            }
        }
        return ans;
    }

    private static int minimumInRotatedSortedArray_dups(ArrayList<Integer> arr, int n) {
        int low = 0;
        int high = n - 1;
        int ans = Integer.MAX_VALUE;

        while(low <= high) {
            int mid = (low + high)/2;
            ans = Math.min(ans, arr.get(mid)); //To ensure that 2 2 2 2 2 case doesn't return INT_MAX
            if (arr.get(low) == arr.get(mid) && arr.get(mid) == arr.get(high)) { //Handle duplicates.
                low++;
                high--;
                continue;
            }

            if (arr.get(low) <= arr.get(mid)) {
                ans = Math.min(arr.get(low), ans);
                low = mid + 1;
            } else {
                ans = Math.min(arr.get(mid), ans);
                high = mid - 1;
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
        
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int n = sc.nextInt();
        ArrayList<Integer> input = new ArrayList<>();
        
        for(int y = 0; y < n; y++) {
            if (sc.hasNextInt()) {
                input.add(sc.nextInt());
            }
        }

        int min = minimumInRotatedSortedArray(input, n);
        //System.out.println(min);
        System.out.println(minimumInRotatedSortedArray_dups(input, n));
       
        sc.close();
    }
}

