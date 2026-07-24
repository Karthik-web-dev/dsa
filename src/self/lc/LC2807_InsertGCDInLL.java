class ListNode {
  int val;
  ListNode next;

  ListNode() {}

  ListNode(int val) { this.val = val; }

  ListNode(int val, ListNode next) {
    this.val = val;
    this.next = next;
  }
}

class Solution {
  public int gcd(int a, int b) { return b == 0 ? a : gcd(b, a % b); }

  public ListNode insertGreatestCommonDivisors(ListNode head) {
    ListNode temp = head;
    while (temp != null && temp.next != null) {
      int num = gcd(temp.val, temp.next.val);
      ListNode newNode = new ListNode(num);
      newNode.next = temp.next;
      temp.next = newNode;
      temp = newNode.next;
    }
    return head;
  }
}
