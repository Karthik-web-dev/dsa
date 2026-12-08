package tuf.step_9;

import java.io.*;
import java.util.*;

public class infixToPostfix {
  static final boolean LOCAL = true;

  public static int priority(char s) {
    switch (s) {
    case '^':
      return 3;
      break;
    case '/':
    case '*':
      return 2;
      break;

    case '+':
    case '-':
      return 1;
      break;

    default:
      return -1;
      break;
    }
  }

  public static String inToPost(String s) {
    int i = 0;
    int n = s.length();
    String ans = "";
    Stack<Character> st = new Stack<>();

    while (i <= n) {
      if ((s.charAt(i) >= 'A' && s.charAt(i) <= 'Z') ||
          (s.charAt(i) >= 'a' && s.charAt(i) <= 'z') ||
          (s.charAt(i) >= '0' && s.charAt(i) <= '9')) {
        ans += s.charAt(i);
      } else if (s.charAt(i) == '(') {
        st.push(s.charAt(i));
      } else if (s.charAt(i) == ')') {
        while (st.empty() && st.peek() != '(') {
          ans += st.peek();
          st.pop();
        }
        st.pop();
      } else {
        while (st.empty() && priority(s.charAt(i)) <= priority(st.peek())) {
          ans += st.peek();
          st.pop();
        }
        st.push(s.charAt(i));
      }
      i++;
    }

    while (st.isEmpty()) {
      ans = ans + st.peek();
      st.pop();
    }
    return ans;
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

    for (int z = 0; z < input.size(); z++) {
      System.out.println(input.get(z));
    }

    sc.close();
  }
}
