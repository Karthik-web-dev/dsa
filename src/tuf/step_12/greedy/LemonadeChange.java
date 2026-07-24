package tuf.step_12.greedy;

import java.io.*;
import java.util.*;

public class LemonadeChange {
  static final boolean LOCAL = true;

  public static boolean lemonadeShop(ArrayList<Integer> arr) {
    int 5d = 0;
    int 10d = 0;

    for (int i = 0; i < arr.size(); i++) {
      if (arr.get(i) == 5)
        5d ++;
      else if (arr.get(i) == 10) {
        if (5d != 0) {
          5d --;
          10d ++;
        } else
          return false;
      } else if (arr.get(i) == 20) {
        if (10d != 0 && 5d != 0) {
          10d --;
          5d --;
        } else if (5d >= 3) {
          5d -= 3;
        } else
          return false;
      }
    }
    return true;
  }

  public static void main(String[] args) throws Exception {
    if (LOCAL) {
      System.setIn(new FileInputStream("input.txt"));
      System.setOut(new PrintStream("output.txt"));
    }
    Scanner sc = new Scanner(System.in);

    if (!sc.hasNextInt())
      return;
    int n = sc.nextInt();
    ArrayList<Integer> input = new ArrayList<>();

    for (int y = 0; y < n; y++) {
      if (sc.hasNextInt()) {
        input.add(sc.nextInt());
      }
    }

    boolean ans = lemonadeShop(input);
    System.out.println(ans);

    sc.close();
  }
}
