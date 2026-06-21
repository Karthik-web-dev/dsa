package tuf.step_3.arrays.easy;

import java.io.*;
import java.util.*;

public class LeftRotateArray {
    static final boolean LOCAL = true;

    //Optimal by itself: T.C : O(N), S.C : O(1)
    public static void leftRotateBy1(ArrayList<Integer> arr) {
        int firstElement = arr.get(0);
        for(int i = 1; i < arr.size(); i++) {
            arr.set(i-1, arr.get(i));
        }
        arr.set(arr.size() - 1, firstElement);
    }

    public static void mySoln_leftRotateByK(ArrayList<Integer> arr, int k) {
        k = k % arr.size();
        ArrayList<Integer> result = new ArrayList<>();

        int j = k;
        for(; j < arr.size(); j++) {
            result.add(arr.get(j));
        }

        for (int i = 0; i < k; i++) {
           result.add(arr.get(i));
        }

        for(int l = 0; l < arr.size(); l++) {
            arr.set(l, result.get(l));
        }
    }

    public static void leftRotateByK_Brute(ArrayList<Integer> arr, int d) {
        int n = arr.size();
        d = d % n;

        ArrayList<Integer> temp = new ArrayList<>();
        for (int i = 0; i < d; i++) {
            temp.add(i, arr.get(i));
        }

        for (int i = d; i < n; i++) {
            arr.set(i-d, arr.get(i));
        }

        for (int i = n - d; i < n; i++) {
            arr.set(i, temp.get(i - (n-d)));
        }
    }

    private static void Reverse(ArrayList<Integer> arr, int start, int end) {
        while(start <= end) {
            int temp = arr.get(start);
            arr.set(start, arr.get(end));
            arr.set(end, temp);
            start++;
            end--;
        }
    }

    public static void leftRotateByK_Optimal(ArrayList<Integer> arr, int d) {
        Reverse(arr, 0, d-1);
        Reverse(arr, d, arr.size() - 1);
        Reverse(arr, 0, arr.size() - 1);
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

//        leftRotateBy1(input);
//        mySoln_leftRotateByK(input, 3);
//        leftRotateByK_Brute(input, 4);
        leftRotateByK_Optimal(input, 3);


        for (int z = 0; z < input.size(); z++) {
            System.out.println(input.get(z));
        }
    }
}

/*
* Brute-Force Approach:
*   - The brute force approach involves creating another array.
*   Consider an example 1,2,3,4,5,6,7 and k = 3
*   So left rotate will be : 4,5,6,7,1,2,3. Notice that the index of first element(1) is now 4 = 7 -3
*       => new index = n - k;
*   Now for element(4) the index has changed from 3 to 0 which is i - k => 3 - 3 = 0.
*
*   So in my soln, we have looped from k to N so that the other half (4,5,6,7) is added first in result
*   Then in second loop, we have looped from 0 to k and added the second half (1,2,3) to the end of
*   resultant array.
*
*   Time Complexity : O(n)
*   Extra Space Complexity : O(n)
*
* Optimal Approach:
*   - In this approach lets take an example 1,2,3,4,5,6,7 and we need to reverse it by d = 3
*   - So first i'll reverse the first three elements making it 3 2 1 4 5 6 7 then i'll reverse the next
*     n - k elements to make it 3 2 1 7 6 5 4
*   - Now i will reverse the whole array again to convert it to 4 5 6 7 1 2 3. pretty neat right?
*
*   Time Compelxity : O(d) + O(n - d) + O(n) = O(2n) (it increased a little but compensated for less space)
*   Extra space : O(1)
* */
