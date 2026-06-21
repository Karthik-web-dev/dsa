package tuf.step_3.arrays.medium;

import java.io.*;
import java.util.*;

public class StockBuyAndSell {
    static final boolean LOCAL = true;

    private static int stockBuyAndSell(ArrayList<Integer> arr) {
        int n = arr.size();
        int mini = arr.get(0);
        int profit = 0;
        for(int i = 1; i < n; i++) {
            int cost = arr.get(i) - mini;
            profit = Math.max(profit, cost);
            mini = Math.min(mini, arr.get(i));
        }
        return profit;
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

        int profit = stockBuyAndSell(input);

        System.out.println(profit);
    }
}