package self;

import java.io.*;
import java.util.*;

public class LC1752_ChkArraySortedOrRotated {
    static final boolean LOCAL = true;

    private static boolean rotate_arr(ArrayList<Integer> arr) { //left rotate
        int drop = 0;
        for(int j = 1; j < arr.size(); j++) {
            if(arr.get(j-1) > arr.get(j)) {
                drop++;
            }
            if (drop >= 1) {
                if(arr.get(0) < arr.get(arr.size() - 1)) {
                    return false;
                }
                return true;
            }
        }
        return true;
    }

    private static boolean check(ArrayList<Integer> nums) {
        return rotate_arr(nums);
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

        boolean isSorted = check(input);
        System.out.print(isSorted + "\n");

        for (int z = 0; z < n; z++) {
            System.out.println(input.get(z));
        }
    }
}

/*

Given an array nums, return true if the array was originally sorted in non-decreasing order,
then rotated some number of positions (including zero). Otherwise, return false.
There may be duplicates in the original array.

Note: An array A rotated by x positions results in an array B of the same length such that
B[i] == A[(i+x) % A.length] for every valid index i.



Example 1:
Input: nums = [3,4,5,1,2]
Output: true
Explanation: [1,2,3,4,5] is the original sorted array.
You can rotate the array by x = 2 positions to begin on the element of value 3: [3,4,5,1,2].

Example 2:
Input: nums = [2,1,3,4]
Output: false
Explanation: There is no sorted array once rotated that can make nums.

Example 3:
Input: nums = [1,2,3]
Output: true
Explanation: [1,2,3] is the original sorted array.
You can rotate the array by x = 0 positions (i.e. no rotation) to make nums.


Constraints:

1 <= nums.length <= 100
1 <= nums[i] <= 100

* */