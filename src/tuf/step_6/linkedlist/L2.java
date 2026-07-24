package tuf.step_6.linkedlist;

import java.io.*;
import java.util.*;

public class L2 {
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

  public static int lengthOfLL(Node head) {
    int count = 0;
    Node temp = head;
    while (temp != null) {
      temp = temp.next;
      count++;
    }
    return count;
  }

  public static Node deleteHead(Node head) {
    if (head == null)
      return head;
    head = head.next;
    // free or delete head in C++
    return head;
  }

  public static Node deleteTail(Node head) {
    if (head == null || head.next == null)
      return null;
    Node temp = head;
    while (temp.next.next != null) {
      temp = temp.next;
    }
    // In C++ delete temp->next;
    temp.next = null;
    return head;
  }

  public static Node deleteKth(Node head, int k) {
    if (head == null)
      return null;
    if (k == 1)
      return head.next;

    Node temp = head;
    int counter = 1;

    while (temp != null && temp.next != null) {
      if (counter == k - 1) {
        temp.next = temp.next.next;
        break;
      }
      temp = temp.next;
      counter++;
    }
    return head;
  }

  public static Node insertHead(Node head, int val) {
    return new Node(val, head);
  }

  public static Node insertTail(Node head, int val) {
    if (head == null)
      return new Node(val);
    Node temp = head;
    Node element = new Node(val);
    while (temp.next != null) {
      temp = temp.next;
    }
    temp.next = element;
    return head;
  }

  public static Node insertKth(Node head, int k, int val) {
    Node element = new Node(val);
    if (head == null || k == 1) {
      element.next = head;
      return element;
    }

    Node temp = head;
    int counter = 1;
    while (counter != k - 1) {
      temp = temp.next;
      counter++;
    }

    if (temp == null) {
      System.out.println("ERROR: Out of bounds");
      return head;
    }
    element.next = temp.next;
    temp.next = element;
    return head;
  }

  public static void main(String[] args) throws Exception {
    if (LOCAL) {
      System.setIn(new FileInputStream("input.txt"));
      System.setOut(new PrintStream("output.txt"));
    }
    Scanner sc = new Scanner(System.in);

    if (!sc.hasNextInt()) {
      sc.close();
      return;
    }
    int n = sc.nextInt();
    ArrayList<Integer> input = new ArrayList<>();

    for (int y = 0; y < n; y++) {
      if (sc.hasNextInt()) {
        input.add(sc.nextInt());
      }
    }

    Node head = convertArr2LL(input);
    head = deleteHead(head);

    head = deleteTail(head);

    head = deleteKth(head, 2);

    head = insertHead(head, 0);

    head = insertTail(head, 1);

    head = insertKth(head, 2, 100);

    Node temp = head;
    while (temp != null) {
      System.out.print(temp.data + "\n");
      temp = temp.next;
    }
    sc.close();
  }
}
/*
 *
 * */
