package tuf.step_4.binarySearch.bson1D;

import java.io.*;
import java.util.*;

public class FindPeakElement {
    static final boolean LOCAL = true;

    private static int findpeakelement_brute(ArrayList<Integer> arr, int n) {
        for (int i = 0; i < n; i++) {
            if ((i == 0 || arr.get(i-1) < arr.get(i) && (i == n - 1 || arr.get(i) > arr.get(i+1)))) return arr.get(i);
        }
        return -1;
    }

    private static int findpeakelement_optimal(ArrayList<Integer> arr, int n) {
        int low = 1;
        int high = n - 2;

        if ((arr.get(0) > arr.get(1)) || n == 1) return arr.get(0);
        if (arr.get(n-1) > arr.get(n-2)) return arr.get(n-1);

        while(low <= high) {
            int mid = (low + high)/2;
            if((arr.get(mid-1) < arr.get(mid) && arr.get(mid) > arr.get(mid+1))) return arr.get(mid);
            //Element on increasing part
            else if (arr.get(mid - 1) < arr.get(mid)) {
                low = mid + 1;
            } 
            else { //This case automatically handles multiple peak edge case as well, it handles arr[mid] > arr[mid+1] and multiple edge cases
                high = mid - 1;
            }
        }
        return -1;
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
        System.out.println(findpeakelement_brute(input, n));
        System.out.println(findpeakelement_optimal(input, n));
        
        sc.close();
    }
}

/* NOTE:
 * What is peak element? arr[i - 1] < arr[i] > arr[i + 1]. An array can have multiple peaks.
 * Ex: 1 2 3 4 5 6 7 8 5 1 -> 8 is basically >7 and >5 so 8 is peak
 * Ex: 1 2 1 3 5 6 4 -> 2 and 6 are peaks here, you can return any one of the peaks.
 * Ex: 1 2 3 4 5 -> WARNING: In some problems, you are expected to assume that the array is -inf 1 2 3 4 5 -inf so peak is 5
 * Ex: 5 4 2 3 1 -> 5 is the peak since it looks like -inf 5 4 2 3 1 +inf.
 *
 * Brute Force : Do a linear iteration and check left and right.T.C -> O(N), S.C -> O(1)
 * Optimal Approach:
 *  Solve it for one peak then we can expand it for multiple peak solutions.
 *
 *
 * */

