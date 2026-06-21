package tuf.step_3.arrays.easy;

import java.io.*;
import java.util.*;

public class LongestSubarrayWithSumK {
  static final boolean LOCAL = true;

  private static int longestSubArrayK_pos_brute_O3(ArrayList<Integer> arr,
                                                   int K) {
    int n = arr.size();
    int maxLen = 0;

    for (int i = 0; i < n; i++) {
      for (int j = i; j < n; j++) {
        int sum = 0;
        for (int k = i; k < j; k++) {
          sum += arr.get(k);
        }

        if (sum == K && (j - i + 1) > maxLen) {
          maxLen = j - i + 1;
        }
      }
    }
    return maxLen;
  }

  private static int longestSubArrayK_pos_brute_O2(ArrayList<Integer> arr,
                                                   int K) {
    int n = arr.size();
    int maxLen = 0;

    for (int i = 0; i < n; i++) {
      int sum = 0;
      for (int j = i; j < n; j++) {
        sum += arr.get(j);
        if (sum == K && (j - i + 1) > maxLen) {
          maxLen = j - i + 1;
        }
      }
    }
    return maxLen;
  }

  private static int longestSubArrayK_pos_better(ArrayList<Integer> arr,
                                                 int k) {
    Map<> hashmap = new HashMap<>();
    int sum = 0;
    int maxLen = 0;
    for (int i = 0; i < arr.size(); i++) {
      sum += arr.get(i);
      if (sum == k) {
        maxLen = max(maxLen, i + 1);
      }
      int rem = sum - k;
      if (hashmap.get(rem) != hashmap.end()) {
        int len = i - hashmap.get(rem);
        maxLen = max(maxLen, len);
      }
      hashmap.set(rem, i);
    }
    return maxLen;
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

    // function

    for (int z = 0; z < n; z++) {
      System.out.println(input.get(z));
    }
  }
}

/*
 * Continuous sections of an array = subarray
 * Not continuous = subsequence
 *
 * Brute Force Approach:
 *
 */
