package tuf.step_4.binarySearch.bson1D;

import java.io.*;
import java.util.*;

public class RotatedHowManyTimes {
    static final boolean LOCAL = true;
    //TODO:
    private static int rotationCount(ArrayList<Integer> arr, int n) {
        int low = 0;
        int high = n - 1;
        int ans = Integer.MAX_VALUE;

        while(low <= high) {
            if(arr.get(low) <= arr.get(high)) {
               ans = Math.min(ans, arr.get(low));
               break;
            }
            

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
        
        System.out.println(rotationCount(input, n));

        sc.close();
    }
}

