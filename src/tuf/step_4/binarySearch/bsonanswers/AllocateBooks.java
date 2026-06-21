package tuf.step_4.binarySearch.bsonanswers;

import java.io.*;
import java.util.*;

public class AllocateBooks {
    static final boolean LOCAL = true;

    private static boolean isPossible(ArrayList<Integer> books, int threshold, int students) {
        int num = 1;
        int load = 0;
        for (int i = 0; i < books.size(); i++) {
            if (load + books.get(i) > threshold) {
                load = books.get(i);
                num++;
            } else {
                load += books.get(i);
            }
        }
        return (num <= students);
    }

    private static int allocateBooks(ArrayList<Integer> books, int n, int students) {
        if (students > n) return -1;
        int low = Integer.MIN_VALUE;
        int high = 0; 

        for (int i = 0; i < n; i++) {
            low = Math.max(low, books.get(i)); // WARNING: Math.min also works but it's slower 
            high += books.get(i);
        }

        while(low <= high) {
            int mid = low + (high - low)/2;
            if(isPossible(books, mid, students)) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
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
        int students = sc.nextInt();
        int n = sc.nextInt();
        ArrayList<Integer> input = new ArrayList<>();
        
        for(int y = 0; y < n; y++) {
            if (sc.hasNextInt()) {
                input.add(sc.nextInt());
            }
        }
        
        System.out.println(allocateBooks(input, n, students));

        sc.close();
    }
}

