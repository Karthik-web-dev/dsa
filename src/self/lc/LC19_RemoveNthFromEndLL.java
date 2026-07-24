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
  public ListNode removeNthFromEnd(ListNode head, int n) {
    if (head == null)
      return null;
    ListNode slow = head;
    ListNode fast = slow;
    ListNode prev = null;
    int tracker = 0;
    while (fast != null) {
      fast = fast.next;
      tracker++;
      if (tracker > n) {
        prev = slow;
        slow = slow.next;
      }
    }
    if (prev == null)
      return head.next;
    prev.next = slow.next;
    return head;
  }
}

/*
 * FIX::
 * the key insight in Remove Nth Node From End is that this is not the same
 * fast/slow pattern as finding the middle.
 * In the middle-node problem, the trick is a speed ratio (slow moves 1 step,
 * fast moves 2), but here both pointers move at the same speed.
 * The goal is to maintain a fixed gap of n nodes between fast and slow.
 * I can either create that gap upfront by advancing fast n times,
 * or conceptually think of it as letting fast build a lead before slow starts
 * moving.
 * Once the gap exists, moving both pointers together preserves it
 * automatically.
 * When fast reaches the end of the list, slow will be exactly n nodes behind,
 * which places it either on the target node or, more conveniently for deletion,
 * on the node immediately before the target. The only special case is when the
 * node to delete is the head,
 * because then there is no previous node (prev == null), so I must update head
 * directly.
 * The important lesson is that the power of two-pointer techniques comes from
 * maintaining an invariant:
 * for middle-node problems the invariant is a speed ratio, while for
 * nth-from-end problems the invariant is a fixed distance between pointers.
 *
 */
