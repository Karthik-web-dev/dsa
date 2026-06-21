package tuf.step_3.arrays.easy;
//Interview problem
import java.io.*;
import java.util.*;

public class SecondLargest {
    static final boolean LOCAL = true;

    private static int secondLargest_better(ArrayList<Integer> nums) {
        int largest = Integer.MIN_VALUE;
        int slargest = 0;
        for(int i = 0; i < nums.size(); i++) {
            if (nums.get(i) > largest) {
                largest = nums.get(i);
            }
        }

        for(int i = 0; i < nums.size(); i++) {
            if(nums.get(i) != largest && nums.get(i) > slargest) {
                slargest = nums.get(i);
            }
        }

        return slargest;
    }

    private static int secondLargest_optimal(ArrayList<Integer> nums) {
        int largest = Integer.MIN_VALUE;
        int slargest = 0;
        for(int i = 0; i < nums.size(); i++) {
            if (nums.get(i) > largest) {
                slargest = largest;
                largest = nums.get(i);
            } else if (nums.get(i) < largest && nums.get(i) > slargest) {
                slargest = nums.get(i);
            }
        }
        return slargest;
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

        System.out.print(secondLargest_better(input));
        System.out.print(secondLargest_optimal(input));
    }
}

/* Brute-Force Approach
 *      - First sort the array using any of the sorting algorithms and print array[n-2]
 *      where n = size;
 */

/* Better-Solution Approach
 *       - First find the largest element by looping through the array and keep second largest as -1
 *       - Then in the second pass check for elements THAT ARE LESS than LARGEST but greater than
 *         previous SECOND_LARGEST so as to find the secondlargest
 */

/* Optimal Approach
 *       - Initialize arr[0] as the largest and slargest as -1 (assuming it's a non-negative array)
 *       - Iterate through the array... if an element is greater than largest then that element is set
 *         as largest so the value previosuly at largest will become second largest.
 *
 * */