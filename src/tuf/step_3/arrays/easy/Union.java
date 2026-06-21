package tuf.step_3.arrays.easy;

import java.io.*;
import java.util.*;

public class Union {
    static final boolean LOCAL = true;

    public static Set<Integer> unionOfSortedArray_brute(ArrayList<Integer> arr1, ArrayList<Integer> arr2) {
        Set<Integer> result = new HashSet<>(arr1);

        for (Integer integer : arr2) {
            result.add(integer);
        }

        return result;
    }

    private static TreeSet<Integer> unionOfSortedArray_optimal(ArrayList<Integer> arr1, ArrayList<Integer> arr2) {
        TreeSet<Integer> result = new TreeSet<>();
        int i = 0;
        int j = 0;
        int n1 = arr1.size();
        int n2 = arr2.size();

        while(i < n1 && j < n2) {
            if(arr1.get(i) <= arr2.get(j)) {
                if(result.isEmpty() || arr1.get(i) != result.last()) {
                    result.add(arr1.get(i));
                }
                i++;
            } else {
                if(result.isEmpty() || arr1.get(j) != result.last()) {
                    result.add(arr2.get(j));
                }
                j++;
            }
        }

        while(i < n1) {
            if(result.isEmpty() || arr1.get(i) != result.last()) {
                result.add(arr1.get(i));
            }
            i++;
        }
        while(j < n2) {
            if(result.isEmpty() || arr1.get(j) != result.last()) {
                result.add(arr2.get(j));
            }
            j++;
        }

        return result;
    }

    public static void main(String[] args) throws Exception {
        if (LOCAL) {
            // Redirect input and output when running locally
            System.setIn(new FileInputStream("input.txt"));
            System.setOut(new PrintStream("output.txt"));
        }
        Scanner sc = new Scanner(System.in);

        int n1 = sc.nextInt();
        ArrayList<Integer> arr1 = new ArrayList<>();
        for (int y = 0; y < n1; y++) {
            int number = sc.nextInt();
            arr1.add(number);
        }

        int n2 = sc.nextInt();
        ArrayList<Integer> arr2 = new ArrayList<>();
        for (int y = 0; y < n2; y++) {
            int number = sc.nextInt();
            arr2.add(number);
        }

        //function
//        Set<Integer> unionArray = unionOfSortedArray_brute(arr1, arr2);
        TreeSet<Integer> unionArray = unionOfSortedArray_optimal(arr1, arr2);
        for (int num : unionArray) {
            System.out.println(num);
        }
    }

}

/* Brute-Force Solution:
        - As this problem involves taking a union of two arrays, in a union all elements must be unique so we
        use a HashSet to append unique values to it.

    Optimal Solution:
        - Use a two pointer approach, one pointer (i) on arr1 and another pointer (j) on arr2
        - Compare arr1[i] and arr2[j] and add the smaller of the two to the union array.
        - If one of the arrays exhausts first, loop through the other array and complete the union.
* */