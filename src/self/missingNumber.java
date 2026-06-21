package self;

import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class missingNumber {
    static final boolean LOCAL = true;

    private static void missingNumber_optimal(ArrayList<Integer> arr) {
        int prevNumber;
        for (int i = 0; i < arr.size() - 1; i++) {
            prevNumber = arr.get(i);
            if(arr.get(i+1) - prevNumber != 1) {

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

        //function

        for (int z = 0; z < n; z++) {
            System.out.println(input.get(z));
        }
    }
}