package tuf.step_6.linkedlist.medProblemsLL;

import java.awt.HeadlessException;
import java.io.*;
import java.util.*;

public class sortALL {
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

  public static Node findMiddle(Node head) {
    Node fast = head.next;
    Node slow = head;
    while (fast != null && fast.next != null) {
      fast = fast.next.next;
      slow = slow.next;
    }
    return slow;
  }

  public static Node merge(Node leftHead, Node rightHead) {
    Node dummyNode = new Node(-1);
    Node temp = dummyNode;
    while (leftHead != null && rightHead != null) {
      if (leftHead.data < rightHead.data) {
        temp.next = leftHead;
        temp = leftHead;
        leftHead = leftHead.next;
      } else {
        temp.next = rightHead;
        temp = rightHead;
        rightHead = rightHead.next;
      }
    }
    if (leftHead != null)
      temp.next = leftHead;
    else
      temp.next = rightHead;

    return dummyNode.next;
  }

  public static Node sortLL(Node head) {
    if (head == null || head.next == null)
      return head;

    Node middle = findMiddle(head);
    Node lefthead = sortLL(middle.next);
    middle.next = null;
    middle = sortLL(head);

    return merge(head, middle);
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

    Node head = convertArr2LL(input);
    head = sortLL(head);

    Node temp = head;
    while (temp != null) {
      System.out.print(temp.data + "\n");
      temp = temp.next;
    }

    sc.close();
  }
}
