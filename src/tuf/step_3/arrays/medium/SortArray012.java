package tuf.step_3.arrays.medium;

import java.io.*;
import java.util.*;

public class SortArray012 {
    static final boolean LOCAL = true;

    private static void sortArray012_better(ArrayList<Integer> arr) {
        int count0 = 0;
        int count1 = 0;
        int count2 = 0;

        for(Integer i: arr) {
            if(i == 0) count0++;
            else if(i == 1) count1++;
            else count2++;
        }

        for(int i = 0; i < count0; i++) arr.set(i, 0);
        for(int j = count0; j < count0+count1; j++) arr.set(j, 1);
        for(int k = count0+count1; k < arr.size(); k++) arr.set(k, 2);
    }

    private static void sortArray012_optimal(ArrayList<Integer> arr) {
        int n = arr.size();
        int low = 0;
        int mid = 0;
        int high = n-1;

        while (mid <= high) {
            if (arr.get(mid) == 0) {
                int temp =  arr.get(low);
                arr.set(low, arr.get(mid));
                arr.set(mid, temp);
                low++;
                mid++;

            } else if (arr.get(mid) == 1) {
                mid++;
            } else {
                int temp =  arr.get(mid);
                arr.set(mid, arr.get(high));
                arr.set(high, temp);
                high--;
            }
        }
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

        sortArray012_better(input);

        for (int z = 0; z < n; z++) {
            System.out.println(input.get(z));
        }
    }
}

/*

* Brute-Force approach:
*   Use any sorting algo (like merge/quick) and sort it. Meh.
*   T.C : O(NlogN), S.C: O(N) [in merge sort]
*
* Better Approach:
*   - Use counting approach. Pass through the array once to find the number of 0s, 1s and 2s, now iterate from
*     0 to count0, count0 to count0+count1, count0+count1 to count2 and modify the ARRAY in place.
*     T.C: O(2N), S.C: O(1)
*
* Optimal Solution:
*   - Dutch National Flag Algorithm (refer notes for dry run)
*       This algorithm has 3 rules:
*           [0 ... low-1] -> extreme left should be 0
*           [low ... mid-1] -> 1
*           [high+1 ... n-1] -> extreme right should be 2
*           *) [mid ... high] is filled with unsorted random values (in this problem) -> this is where your array lies. (initially)
*
*       - Initially the low and mid point to 0th index of the array. Then depending upon the value of arr[mid], the 3
*       pointer are changed.
*
*       arr[mid] can have only 3 values : 0, 1, 2
*       case 0:
*           When the value is 0, we swap mid and low. Now the portion from 0 to low is sorted, mid+1 to high-1 is unsorted.
*           So we do low++ and mid++
*       case 1:
*           When the value is 1, we do nothing, just move the mid by 1. So now the sorted part is 0 to mid-1 and high to n-1
*       case 2:
*           When the value is 2, we swap mid and high and decrement high by 1. Now the sorted part is 0 to low-1 and high to n-1
*
*       When the mid passes high we can say that the array is sorted because mid to high portion was unsorted according to the
*       3 rules of dutch flag algo.
*
*       T.C: O(N), S.C: O(1)
*
* */