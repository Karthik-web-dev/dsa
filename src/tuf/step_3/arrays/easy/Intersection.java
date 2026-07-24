package tuf.step_3.arrays.easy;

import java.io.*;
import java.util.*;

public class Intersection {
    static final boolean LOCAL = true;

    private static ArrayList<Integer> intersectionOfSortedArrays_brute(ArrayList<Integer> arr1,
            ArrayList<Integer> arr2) {
        System.out.println("Hello!");
        ArrayList<Integer> arr = new ArrayList<>();
        return arr;
    }

    private static ArrayList<Integer> intersectionOfSortedArrays_optimal(ArrayList<Integer> arr1,
            ArrayList<Integer> arr2) {
        ArrayList<Integer> result = new ArrayList<>();
        int i = 0;
        int j = 0;
        int n1 = arr1.size();
        int n2 = arr2.size();

        while (i < n1 && j < n2) {
            if (arr1.get(i) <= arr2.get(j)) {
                if (result.isEmpty() || arr1.get(i) != result.get(result.size() - 1)) {
                    result.add(arr1.get(i));
                }
                i++;
            } else {
                if (result.isEmpty() || arr1.get(j) != result.get(result.size() - 1)) {
                    result.add(arr2.get(j));
                }
                j++;
            }
        }

        while (i < n1) {
            if (result.isEmpty() || arr1.get(i) != result.get(result.size() - 1)) {
                result.add(arr1.get(i));
            }
            i++;
        }
        while (j < n2) {
            if (result.isEmpty() || arr1.get(j) != result.get(result.size() - 1)) {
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

        ArrayList<Integer> unionArray = intersectionOfSortedArrays_brute(arr1, arr2);

        for (int num : unionArray) {
            System.out.println(num);
        }
    }
}
