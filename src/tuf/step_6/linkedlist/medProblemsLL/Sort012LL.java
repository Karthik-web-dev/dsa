package tuf.step_6.linkedlist.medProblemsLL;

import java.io.*;
import java.util.*;

public class Sort012LL {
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

  public static Node sort0122InALL(Node head) {
    if (head == null || head.next == null)
      return head;
    Node zero = new Node(-1);
    Node one = new Node(-1);
    Node two = new Node(-1);

    Node L0 = zero;
    Node L1 = one;
    Node L2 = two;

    Node temp = head;
    while (temp != null) {
      if (temp.data == 0) {
        L0.next = temp;
        L0 = L0.next;
      }

      else if (temp.data == 1) {
        L1.next = temp;
        L1 = L1.next;
      }

      else if (temp.data == 2) {
        L2.next = temp;
        L2 = L2.next;
      }
      temp = temp.next;
    }

    L0.next = one.next;
    L1.next = two.next;
    L2.next = null;
    return zero.next;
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

    head = sort0122InALL(head);

    Node temp = head;
    while (temp != null) {
      System.out.print(temp.data + "\n");
      temp = temp.next;
    }
    sc.close();
  }
}
