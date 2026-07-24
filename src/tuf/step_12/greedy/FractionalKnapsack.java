package tuf.step_12.greedy;

import java.io.*;
import java.util.*;

public class FractionalKnapsack {
  static final boolean LOCAL = true;

  public static int fractionalknapsack(ArrayList<Integer> arr, int w) {
  }

  public static void main(String[] args) throws Exception {
    if (LOCAL) {
      System.setIn(new FileInputStream("input.txt"));
      System.setOut(new PrintStream("output.txt"));
    }
    Scanner sc = new Scanner(System.in);

    if (!sc.hasNextInt())
      return;

    int w = sc.nextInt();

    int n = sc.nextInt();
    ArrayList<Integer> input = new ArrayList<>();

    for (int y = 0; y < n; y++) {
      if (sc.hasNextInt()) {
        input.add(sc.nextInt());
      }
    }

    int ans = fractionalknapsack(input, w);
    System.out.println(ans);
    sc.close();
  }
}
/*
 * You are given an array with weights and it's value in a tuple like this :
 * [ (100, 20), (60, 10), (100, 50), (200, 50) ]
 * | |
 * value number
 * And an int variable which consists of the total number of stuff that you can
 * take. The problem is called fractional knapscak that means that you can take
 * 10-20 out of 50 bags for example. One way to do this is take : [100, 20],
 * [60, 10], [100, 50] and [200, 10] here weights = 90 which matches W = 90. And
 * the value is: 100 + 60 + 100 + 200
 *
 */
