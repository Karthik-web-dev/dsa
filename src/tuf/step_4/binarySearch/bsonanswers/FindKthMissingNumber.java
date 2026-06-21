package tuf.step_4.binarySearch.bsonanswers;

import java.io.*;
import java.util.*;

public class FindKthMissingNumber {
    static final boolean LOCAL = true;

    private static int kthmissingNumber(ArrayList<Integer> arr, int k) {
        int n = arr.size();
        int low = 0;
        int high = n - 1;
        // for (int i = 0; i < n; i++){
        //     high = Math.max(high, arr.get(i));
        // }
        while(low <= high) {
            int mid = low + (high - low)/2;
            int missing = arr.get(mid) - (mid + 1);
            if(missing < k){
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return (low + k);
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

      System.out.println(kthmissingNumber(input, k)); 
        sc.close();
    }
}

