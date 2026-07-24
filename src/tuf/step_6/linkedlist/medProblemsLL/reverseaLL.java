package tuf.step_6.linkedlist.medProblemsLL;

import java.io.*;
import java.util.*;

public class reverseaLL {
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

  public static Node reverseaLL_iterative(Node head) {
    Node temp = head;
    Node prev = null;
    while (temp != null) {
      Node front = temp.next;
      temp.next = prev;
      prev = temp;
      temp = front;
    }
    return prev;
  }

  public static Node reverseaLL_recursive(Node head) {
    if (head == null || head.next == null) {
      return head;
    }
    Node newHead = reverseaLL_recursive(head.next);
    Node front = head.next;
    front.next = head;
    head.next = null;
    return newHead;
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
    head = reverseaLL_iterative(head);
    head = reverseaLL_recursive(head);

    Node temp = head;
    while (temp != null) {
      System.out.print(temp.data + "\n");
      temp = temp.next;
    }
    sc.close();
  }
}
