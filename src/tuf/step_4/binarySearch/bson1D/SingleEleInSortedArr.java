package tuf.step_4.binarySearch.bson1D;

import java.io.*;
import java.util.*;

public class SingleEleInSortedArr {
    static final boolean LOCAL = true;

    private static int SingleElementInArr_brute(ArrayList<Integer> arr, int n) {
        if (n == 1) return arr.get(0);
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                if (arr.get(i) != arr.get(i+1)) return arr.get(i);
            }
            else if (i == n - 1) {
                if (arr.get(i) != arr.get(i-1)) return arr.get(i);
            } else {
                if (arr.get(i) != arr.get(i-1) && arr.get(i) != arr.get(i+1)) return arr.get(i);
            }
        }
        return -1;
    }


    private static int SingleElementInArr_optimal(ArrayList<Integer> arr, int n) {
        if (n == 1) return arr.get(i);
        if (arr.get(0) != arr.get(1)) return arr.get(0);
        if (arr.get(n-1) != arr.get(n-2)) return arr.get(n-1);
        int low = 1;
        int high = n-2;

        while (low <= high) {
            int mid = (low + high)/2;
            if (arr.get(mid) != arr.get(mid+1) && arr.get(mid) != arr.get(mid-1)) return arr.get(mid);
            //I'm on the left half, element on the right.
            if ((mid % 2 == 1 && arr.get(mid-1) == arr.get(mid)) || (mid % 2 == 0 && arr.get(mid+1) == arr.get(mid))) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1; //dummy statement so the syntax/code is valid.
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

       System.out.println(SingleElementInArr_optimal(input, n)); 
       
        sc.close();
    }
}

/* 1 1 2 2 3 3 4 5 5 6 6
 * WARNING: The problem statement states that the numbers WILL SURELY appear twice.
 *
 * Brute Force :
 *  Use XOR and one pass OR compare the left and right elements of the selected element in one pass.
 *  T.C = O(N) NOTE: Always remember edge cases such as leftmost and rightmost i.e 0 and n-1
 * 
 * Optimal Approach: 
 * Using BS:
 *  (1, 1) (2, 2) (3, 3) 4 (5, 5) (6, 6) 
 *Even  O   E  O   E  O  E  O  E   O  E -> Index type. Observe 4, the index pattern shifts from (E, O)-> Left half to (O, E)-> Right half
 *  ISSUE: One way is to, check left and right, but then we have lot of edge cases so meh... let's do something else
 *  FIX: We can trim down the search space to idx 1 and idx 9 and check the edge cases.
 * 
 * Now let's perform BS. Mid = 1+9/2 = 5
 * The fifth idx element is 3o, The left and right will be checked and we see that the left part (4th idx) is equal to mid.
 * Hence we eliminate the left side and continue the process on the right.
 *
 * T.C = O(Log2n)
 * */
