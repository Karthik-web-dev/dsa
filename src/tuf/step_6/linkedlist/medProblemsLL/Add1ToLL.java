package tuf.step_6.linkedlist.medProblemsLL;

import java.io.*;
import java.util.*;

public class Add1ToLL {
  static final boolean LOCAL = true;

  public static class Node {
    int data;
    Node next;

    public Node(int data1, Node next1) {
      this.data = data1;
      this.next = next1;
    }

    public Node(int data1) {
      this.data = data1;
    }
  }

  public static Node convertArr2LL(ArrayList<Integer> arr) {
    Node head = new Node(arr.get(0));
    Node mover = head;

    for (int i = 1; i < arr.size(); i++) {
      Node temp = new Node(arr.get(i));
      mover.next = temp;
      mover = temp;
    }
    return head;
  }

  // public static Node add1toLL_brute(Node head) {
  // }

  public static int helper(Node temp) {
    if (temp == null) {
      return 1;
    }
    int carry = helper(temp.next);
    temp.data = temp.data + carry;
    if (temp.data < 10)
      return 0;
    temp.data = 0;
    return 1;
  }

  public static Node add1ToLL_optimal(Node head) {
    int carry = helper(head);
    if (carry == 1) {
      Node newNode = new Node(1);
      newNode.next = head;
      return newNode;
    }

    return head;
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

    Node head = convertArr2LL(input);

    head = add1ToLL_optimal(head);

    Node temp = head;
    while (temp != null) {
      System.out.print(temp.data + "\n");
      temp = temp.next;
    }
    sc.close();
  }
}
