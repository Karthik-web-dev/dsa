package tuf.step_3.arrays.medium;

import java.io.*;
import java.util.*;

public class MajorityElement {
    static final boolean LOCAL = true;

    private static int majorityElement_better(ArrayList<Integer> arr) {
        HashMap<Integer, Integer> hash = new HashMap<>();
        for(Integer i: arr) {
            hash.put(i, hash.getOrDefault(i, 0)+1);
        }

        for (Map.Entry<Integer, Integer> entry : hash.entrySet()) {
            if (entry.getValue() > arr.size() / 2) {
                return entry.getKey();
            }
        }
        return -1;
    }

    private static int majorityElement_optimal(ArrayList<Integer> arr) {
        int n = arr.size();
        int count = 0;
        int el = 0;

        for(int i = 0; i < n; i++) {
            if (count == 0) {
                count = 1;
                el = arr.get(i);
            } else if (el == arr.get(i)) {
                count++;
            } else {
                count--;
            }
        }

        int cnt1 = 0;
        for(int j = 0; j < n; j++) {
            if(el == arr.get(j)) cnt1++;
        }

        if(cnt1 > n/2) return el;
        else return -1;
    }

    public static void main(String[] args) throws Exception {
        if (LOCAL) {
            // Redirect input and output when running locally
            System.setIn(new FileInputStream("input.txt"));
            System.setOut(new PrintStream("output.txt"));
        }
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<Integer> input = new ArrayList<>();
        for (int y = 0; y < n; y++) {
            int number = sc.nextInt();
            input.add(number);
        }

        int better = majorityElement_better(input);
        int optimal = majorityElement_optimal(input);

        System.out.println(better);
        System.out.println(optimal);
    }
}

/*
* Brute Force Approach:
*   - Use the nested loops approach and check if count > N/2
*   T.C: O(N^2), S.C: O(1)
*
* Better Approach:
*   - Use hashing to get the number of occurences (prefereably a HashMap)
*   T.C: O(NlogN) + O(N), S.C: O(N) -> if all unique
*
* Optimal Solution:
*   Moore's Voting Algorithm: (Refer notes)
*       - This is tug of war between elements
*       - We will be keeping two variables, one is element and another will be count.
*       - Init element with some value and do count++ if the next element is same otherwise do count--
*       - When count is 0, we change element to whatever comes next.
*       - This algo can produce incorrect results so we better check if >N/2 as a safer side.
*       T.C: O(N) + O(N -> only in worst case where check is processed)
*       S.C: O(1)
* */