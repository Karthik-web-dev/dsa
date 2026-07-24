package tuf.step_12.greedy;

import java.io.*;
import java.util.*;

public class AssignCookies {
  static final boolean LOCAL = true;

  public static int assign_cookies(ArrayList<Integer> g, ArrayList<Integer> s) {
    int n = g.size();
    int m = s.size();

    int l = 0;
    int r = 0;

    while (l < n && r < m) {
      if (g.get(l) <= s.get(r)) {
        r++;
      }
      l++;
    }
    return r;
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
    ArrayList<Integer> input1 = new ArrayList<>();

    for (int y = 0; y < n; y++) {
      if (sc.hasNextInt()) {
        input1.add(sc.nextInt());
      }
    }

    int m = sc.nextInt();
    ArrayList<Integer> input2 = new ArrayList<>();

    for (int y = 0; y < n; y++) {
      if (sc.hasNextInt()) {
        input2.add(sc.nextInt());
      }
    }

    int ans = assign_cookies(input1, input2);
    System.out.println(ans);

    sc.close();
  }
}
