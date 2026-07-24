package tuf.step_6.linkedlist;

import java.io.*;
import java.util.*;

public class L3 {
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

  public static Node deleteHead(Node head) {
    if (head == null)
      return head;
    if (head.next == null)
      return null;

    head.next.back = null;
    head = head.next;
    return head;
  }

  public static Node deleteTail(Node head) {
    if (head == null)
      return head;
    Node temp = head;
    while (temp.next != null) {
      temp = temp.next;
    }
    temp.back.next = null;
    return head;
  }

  public static Node deleteKth(Node head, int k) {
    if (head == null)
      return null;
    if (head.back == null) {
    }
    Node temp = head;
    int count = 0;
    while (temp != null) {
      count++;
      if (count == k) {
        break;
      }
      temp = temp.next;
    }
    Node prev = temp.back;
    Node front = temp.next;

    if (prev == null && front == null) {
      return null;
    } else if (prev == null) {
      return deleteHead(head);
    } else if (front == null) {
      return deleteTail(head);
    }
    prev.next = front;
    front.back = prev;
    temp.next = null;
    temp.back = null;
    return head;
  }

  public static void deleteNode(Node head, Node temp) {
    Node prev = temp.back;
    Node front = temp.next;

    if (front == null) {
      prev.next = null;
      temp.back = null;
      return;
    }

    prev.next = front;
    front.back = prev;
    temp.next = temp.back = null;
  }

  public static Node insertBeforeHead(Node head, int val) {
    Node temp = new Node(val, head, null);

    head.back = temp;
    return temp;
  }

  public static Node insertBeforeTail(Node head, int val) {
    if (head.next == null) {
      return insertBeforeHead(head, val);
    }
    Node temp = head;
    while (temp.next != null) {
      temp = temp.next;
    }

    Node prev = temp.back;
    Node newNode = new Node(val, temp, prev);

    prev.next = newNode;
    temp.back = newNode;
    return head;
  }

  public static Node insertBeforeKth(Node head, int k, int val) {
    if (k == 1) {
      return insertBeforeHead(head, val);
    }

    Node temp = head;
    int count = 0;
    while (temp != null) {
      count++;
      if (count == k) {
        break;
      }
      temp = temp.next;
    }

    Node newNode = new Node(val, temp, temp.back);
    temp.back.next = newNode;
    temp.back = newNode;
    return head;
  }

  public static void insertBeforeNode(Node node, int val) {
    Node prev = node.back;
    Node newNode = new Node(val, node, prev);
    prev.next = newNode;
    node.back = newNode;
  }

  // public static Node insertAfterHead(Node head, int val) {}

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

    head = deleteHead(head);

    head = deleteTail(head);

    head = deleteKth(head, 2);

    deleteNode(head, head.next.next);

    head = insertBeforeHead(head, 1);

    head = insertBeforeTail(head, 2);

    head = insertBeforeKth(head, 2, 3);

    insertBeforeNode(head.next.next, 4);

    Node temp = head;
    while (temp != null) {
      System.out.print(temp.data + "\n");
      temp = temp.next;
    }

    sc.close();
  }
}
