package tuf.step_9;

import java.io.*;
import java.util.*;

public class L1 {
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

    class Q { // Queue using Arrays
        int size = 10;
        int[] q = { 0 };
        int curSize = 0;
        int start = -1;
        int end = -1;

        void push(int x) {
            if (curSize == size) {
                System.out.println("Queue full");
                return;
            }
            if (curSize == 0) {
                start = 0;
                end = 0;
            } else {
                end = (end + 1) % size;
                q[end] = x;
                curSize += 1;
            }
        }

        int pop(int x) {
            if (curSize == 0) {
                System.out.println("Queue empty");
                return -1;
            }
            int element = q[start];
            if (curSize == 1) {
                start = end = -1;
            } else {
                start = (start + 1) % size;
                curSize -= 1;
                return element;
            }
        }

        int top() {
            if (curSize == 0)
                return -1;
            return q[start];
        }

        int size() {
            return curSize;
        }
    }

    class S_LL { // Stack using linkedlist
        Node top = null;
        int size = 0;

        Node push(int x) {
            Node newNode = new Node(x);
            newNode.next = top;
            top = newNode;
            size += 1;
            return top;
        }

        Node pop(int x) {
            Node temp = top;
            top = top.next;
            temp.next = null;
            size -= 1;
            return top;
        }

        int top() {
            return top.data;
        }

        int size() {
            return size;
        }
    }

    class Q_LL {
        Node start = null;
        Node end = null;
        int size;

        Node push(int x) {
            Node newNode = new Node(x);
            if (start != null) {
                end.next = newNode;
            } else {
                start = end = newNode;
            }
            size++;
            return start;
        }

        Node pop(int x) {
            if (start == null)
                return null;
            Node temp = start;
            start = start.next;
            temp.next = null;
            size--;
            return start;
        }

        int top() {
            if (start == null)
                return -1;
            return start.data;
        }

        int size() {
            return size;
        }
    }

    class S_Q {
        Queue<Integer> q = new LinkedList<>();

        void push(int x) {
            int s = q.size();
            q.add(x);
            for (int i = 0; i < s; i++) {
                q.add(q.peek());
                q.remove();
            }
        }

        void pop() {
            q.remove();
        }

        int top() {
            return q.peek();
        }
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
