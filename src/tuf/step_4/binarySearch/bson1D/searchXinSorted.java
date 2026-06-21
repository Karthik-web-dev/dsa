package tuf.step_4.binarySearch.bson1D;

import java.io.*;
import java.util.*;

public class searchXinSorted {
    static final boolean LOCAL = true;

    private static int binarySearch_iterative(ArrayList<Integer> arr, int n, int target) {
        int low = 0;
        int high = n - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr.get(mid) == target) return mid;
            else if (target > arr.get(mid)) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    private static int binarySearch_recursive(ArrayList<Integer> arr, int target, int low, int high) {
        if (low > high) return -1;

        int mid = (low + high)/2;
        if(arr.get(mid) == target) return mid;
        else if (arr.get(mid) < target) return binarySearch_recursive(arr, target, mid+1, high);
        else return binarySearch_recursive(arr, target, low, mid+1);
    }

    public static void main(String[] args) throws Exception {
        if (LOCAL) {
            // Redirect input and output when running locally
            System.setIn(new FileInputStream("input.txt"));
            System.setOut(new PrintStream("output.txt"));
        }
        Scanner sc = new Scanner(System.in);

        int target = sc.nextInt();
        int n = sc.nextInt();

        ArrayList<Integer> input = new ArrayList<>();
        for (int y = 0; y < n; y++) {
            int number = sc.nextInt();
            input.add(number);
        }

        int it = binarySearch_iterative(input, n, target);
        int re = binarySearch_recursive(input, target, 0, n-1);

        System.out.println(it);
        System.out.println(re);
    }
}

/*
* Binary Search works by trimming the search space, In binary search we always trim the search sapce
* from the center (the mid). When the mid is equal to the target we say that the output is found.
*
*
* NOTE:
* Suppose we have the array like this : 1 2 4 5 6 7 9 and the X in this array is 7 for example
* Set low = 0, high = n -1 (in this case it is: 7 - 1 = 6). 
* So we start by calculating the mid that is low+high/2 which in this case is (0+6)/2 = 3. 
* At index 3 we have the element 5; Now we check if 5 is equal to X. Which clearly in this case is not right.
* Here comes the importance of sorted array. Since 5 < 6 we know that, in a sorted array, the target will lie on the right of the array.
* So what we do is, we set low = mid + 1. This trims down the search space to 5 6 7 9 and now we apply BS again.
*
* FIX: new values : low = 4, high = 6, mid = 5
* And at index 5 we see that the target element 7 is found. 
*
* If the element lied on the left of the array (like 3) then we do high = mid - 1.
*/
