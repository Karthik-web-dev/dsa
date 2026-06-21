package tuf.step_4.binarySearch.bson1D;

import java.io.*;
import java.util.*;

// NOTE:
// Floor : Largest Number in Array <= n
// Ceil : Smallest Number in Array >= n ----> LowerBound --> Just check the not found edge case and return -1;
public class floorandceil {
    static final boolean LOCAL = true;

    private static int floor(ArrayList<Integer> arr, int target, int n) {
        int low = 0;
        int high = n - 1;
        int ans = -1;
        while (low <= high) {
            int mid = (low + high)/2;
            if (arr.get(mid) <= target) {
                ans = arr.get(mid);
                low = mid + 1;
            } else {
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
        
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        ArrayList<Integer> input = new ArrayList<>();
        
        for(int y = 0; y < n; y++) {
            if (sc.hasNextInt()) {
                input.add(sc.nextInt());
            }
        }
            
        sc.close();
    }
}

