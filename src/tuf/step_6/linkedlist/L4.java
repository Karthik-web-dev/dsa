package tuf.step_6.linkedlist;

import java.io.*;
import java.util.*;

public class L4 {
  static final boolean LOCAL = true;

  public static class Node {
    int data;
    Node next;
    Node back;

    public Node(int data1) {
      this.data = data1;
      this.next = null;
      this.back = null;
    }

    public Node(int data1, Node next, Node back) {
      this.data = data1;
      this.next = next;
      this.back = back;
    }
  }

  public static Node convertArr2DLL(ArrayList<Integer> arr) {
    Node head = new Node(arr.get(0));
    Node prev = head;
    for (int i = 1; i < arr.size(); i++) {
      Node temp = new Node(arr.get(i), null, prev);
      prev.next = temp;
      prev = prev.next; // Or prev = temp
    }
    return head;
  }

  public static Node reverseDLL_mysoln(Node head) {
    Node temp = head;
    while (temp.next != null) {
      Node back = temp.back;
      Node front = temp.next;
      temp.back = front;
      temp.next = back;
      temp = temp.back;
    }
    temp.next = temp.back;
    temp.back = null;
    return temp;
  }

  public static Node reverseDLL_mysoln2(Node head) {
    Node temp = head;
    Node newHead = null;
    while (temp != null) {
      Node front = temp.next;
      temp.next = temp.back;
      temp.back = front;
      newHead = temp;
      temp = front;
    }
    return newHead;
  }

  public static Node reverseDLL_striver(Node head) {
    if (head == null || head.next == null) {
      return head;
    }
    Node prev = null;
    Node current = head;
    while (current != null) {
      prev = current.back;
      current.back = current.next;
      current.next = prev;
    }
    return prev.back;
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

    head = reverseDLL_mysoln2(head);

    Node temp = head;
    while (temp != null) {
      System.out.print(temp.data + "\n");
      temp = temp.next;
    }

    sc.close();
  }
}
