package tuf.step_4.binarySearch.bson1D;

import java.io.*;
import java.util.*;

public class NumberOfOccurences {
    static final boolean LOCAL = true;

    private static int[] NumberofOccurences(ArrayList<Integer> arr, int target, int n) {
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

        if(first == -1) return new int[]{-1, -2};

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
        
        if (!sc.hasNextInt()) return;
        int target = sc.nextInt();
        int n = sc.nextInt();
        ArrayList<Integer> input = new ArrayList<>();
        
        int[] firstLastIndexes = NumberofOccurences(input, target, n);
        System.out.println(firstLastIndexes[1] - firstLastIndexes[0] + 1);
       

        sc.close();
    }
}

