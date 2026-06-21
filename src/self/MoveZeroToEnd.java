package self;

import java.io.*;
import java.util.*;

public class MoveZeroToEnd {
    static final boolean LOCAL = true;

    private static void moveZeroes(ArrayList<Integer> arr) {
        for(int i = 0; i < arr.size(); i++) {
            if(arr.get(i) == 0) {
                for(int j = arr.size() - 1; j > i; j--) {
                    if(arr.get(j) != 0) {
                        int temp = arr.get(i);
                        arr.set(i, arr.get(j));
                        arr.set(j, temp);
                        break;
                    }
                }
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

        moveZeroes(input);

        for (int z = 0; z < n; z++) {
            System.out.println(input.get(z));
        }
    }
}