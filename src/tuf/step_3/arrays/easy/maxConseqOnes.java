package tuf.step_3.arrays.easy;

import java.io.*;
import java.util.*;

public class maxConseqOnes {
    static final boolean LOCAL = true;

    private static int maxConsequtiveOnes(ArrayList<Integer> arr) {
        int cnt = 0;
        int maxI = 0;
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i) == 1) {
                cnt++;
                maxI = Math.max(cnt, maxI);
            } else {
                cnt = 0;
            }
        }
        return maxI;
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
        int maxFreq = maxConsequtiveOnes(input);
        System.out.println(maxFreq);
    }
}