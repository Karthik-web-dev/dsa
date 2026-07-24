package tuf.step_6.linkedlist.medProblemsLL;

import java.io.*;
import java.util.*;

public class middleOfLL {
  static final boolean LOCAL = true;

  public static class Node {
    int data;
    Node next;

    public Node(int data1, Node next1) {
      this.data = data1;
      this.next = next1;
    }

    public Node(int data1) { this.data = data1; }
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
  // In brute force jsut do n/2 or (n/2 + 1)th element using 2 passes.

  public static Node middleofLL_optimal(Node head) { // O(n/2)
    if (head == null)
      return head;
    Node temp = head;
    Node slow = head;
    Node fast = slow;

    while (fast != null && fast.next != null) {
      fast = fast.next.next;
      slow = slow.next;
    }
    return slow;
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

    Node head = convertArr2DLL(input);
    Node middle = middleofLL_optimal(head);

    System.out.println(middle.data);

    sc.close();
  }
}
