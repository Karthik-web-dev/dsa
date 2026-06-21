package tuf.step_3.arrays.easy;
//Interview
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class RemoveDuplicatesFromAnArray {
    static final boolean LOCAL = true;

    public static ArrayList mySoln_removeDuplicatesInSorted_optimal(ArrayList<Integer> nums) {
        int pointer = nums.get(0);
        nums.add(pointer);
        ArrayList<Integer> result = new ArrayList<>();
        for(int i = 0; i < nums.size(); i++) {
            if (pointer != nums.get(i)) {
                result.add(nums.get(i));
                pointer = nums.get(i);
            }
        }
        return result;
    }

    public static int removeDuplicatesInSorted_optimal(ArrayList<Integer> nums) {
        int i = 0; //the pointer pointing to the index of non-duplicate array
        for(int j = 1; j < nums.size(); j++) { //the pointer poitning to the index of given array
            if(nums.get(i) != nums.get(j)) {
                nums.set(i+1, nums.get(j)); //i+1 also because i=0 is already present in the array.
                i++; //go to next index of non-duplicate
            }
        }
        return i+1; //size is always max-index + 1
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

        //function
//        ArrayList output = removeDuplicatesInSorted_optimal(input);
        int size = removeDuplicatesInSorted_optimal(input);
        System.out.print(size + "\n\n\n"    );
        for (int z = 0; z < input.size(); z++) {
            System.out.println(input.get(z));
        }
    }
}


/*
 * Brute-Force Approach :
 *       - Loop through the array using a for loop (0 -> n) and insert the elements into a set (DS which
 *       contains unique values)
 *       - Then write a function to iterate over the set and insert into the resultant array and return
 *       the index of the last element.
 *       - T.C = O(NlogN + N) (Insert takes NlogN)
 *       - S.C = O(N)
 *
 * Optimal Approach :
 *      - 2 pointer approach
 *      - Init i (the pointer) as the first element of the array arr[0]
 *      - Now loop through the array to check if arr[i] != arr[j] and
 * */