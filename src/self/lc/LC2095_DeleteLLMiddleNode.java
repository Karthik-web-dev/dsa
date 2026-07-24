class Solution {
  public int lengthOfLL(ListNode head) {
    if (head == null)
      return 0;
    ListNode temp = head;
    int counter = 0;
    while (temp != null) {
      counter++;
      temp = temp.next;
    }
    return counter;
  }

  public ListNode deleteMiddle_mySoln(ListNode head) {
    if (head == null)
      return head;
    if (head.next == null)
      return null;

    int n = lengthOfLL(head);
    int middleIndex = n / 2;
    ListNode temp = head;

    int index = 0;
    while (temp != null && temp.next != null) {
      if (index == middleIndex - 1) {
        temp.next = temp.next.next;
        break;
      }
      temp = temp.next;
      index++;
    }
    return head;
  }

  public ListNode deleteMiddle(ListNode head) {
    if (head == null || head.next == null) {
      return null;
    }
    ListNode temp = head;

    ListNode slow = head;
    ListNode fast = slow.next.next;
    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
    }
    slow.next = slow.next.next;
    return head;
  }
}
/*
 * My solution: T.C O(3n/2), S.C O(1).
 * FIX:
 * Most Optimal Solution : Floyd's Hare and Tortoise Algorithm (Also known as
 * Fast and Slow pointer approach)
 * This algorithm works purely on relative velocity. In this specific problem i
 * have done this technically :
 * Suppose i have a car a and car b starting from point x and moving to y in a
 * straight line.
 * Let their speeds be 10 and 20 resp.
 * So when car b reaches the point y, car a has reached the middle!
 * Hence this works.
 *
 * WARNING:
 * This algorithm also works for cycle detection, espcially in looped
 * structures. Suppose we have an hexagon
 * Like this :
 * Sure. Let's make a 6-node cycle (a hexagon).
 *
 * ```text
 * 1 ----- 2
 * / \
 * 6 3
 * \ /
 * 5 ----- 4
 * ```
 *
 * The cycle is:
 *
 * ```text
 * 1 → 2 → 3 → 4 → 5 → 6 → back to 1
 * ```
 *
 * Both start at node 1.
 *
 * Slow = 1 step
 * Fast = 2 steps
 *
 * ---
 *
 * ### Iteration 0
 *
 * ```text
 * S,F
 * ↓
 * 1 → 2 → 3 → 4 → 5 → 6 → 1 ...
 * ```
 *
 * Both at node 1.
 *
 * ---
 *
 * ### Iteration 1
 *
 * Slow:
 *
 * ```text
 * 1 → 2
 * ```
 *
 * Fast:
 *
 * ```text
 * 1 → 2 → 3
 * ```
 *
 * ```text
 * 1 ----- 2(S)
 * / \
 * 6 3(F)
 * \ /
 * 5 ----- 4
 * ```
 *
 * Not met.
 *
 * ---
 *
 * ### Iteration 2
 *
 * Slow:
 *
 * ```text
 * 2 → 3
 * ```
 *
 * Fast:
 *
 * ```text
 * 3 → 4 → 5
 * ```
 *
 * ```text
 * 1 ----- 2
 * / \
 * 6 3(S)
 * \ /
 * 5(F)--- 4
 * ```
 *
 * Not met.
 *
 * ---
 *
 * ### Iteration 3
 *
 * Slow:
 *
 * ```text
 * 3 → 4
 * ```
 *
 * Fast:
 *
 * ```text
 * 5 → 6 → 1
 * ```
 *
 * ```text
 * 1(F)--- 2
 * / \
 * 6 3
 * \ /
 * 5 ----- 4(S)
 * ```
 *
 * Not met.
 *
 * ---
 *
 * ### Iteration 4
 *
 * Slow:
 *
 * ```text
 * 4 → 5
 * ```
 *
 * Fast:
 *
 * ```text
 * 1 → 2 → 3
 * ```
 *
 * ```text
 * 1 ----- 2
 * / \
 * 6 3(F)
 * \ /
 * 5(S)--- 4
 * ```
 *
 * Not met.
 *
 * ---
 *
 * ### Iteration 5
 *
 * Slow:
 *
 * ```text
 * 5 → 6
 * ```
 *
 * Fast:
 *
 * ```text
 * 3 → 4 → 5
 * ```
 *
 * ```text
 * 1 ----- 2
 * / \
 * 6(S) 3
 * \ /
 * 5(F)--- 4
 * ```
 *
 * Not met.
 *
 * ---
 *
 * ### Iteration 6
 *
 * Slow:
 *
 * ```text
 * 6 → 1
 * ```
 *
 * Fast:
 *
 * ```text
 * 5 → 6 → 1
 * ```
 *
 * ```text
 * 1(S,F)-- 2
 * / \
 * 6 3
 * \ /
 * 5 ----- 4
 * ```
 *
 * 🎉 They meet at node 1.
 *
 * ---
 *
 * The key observation isn't *where* they meet.
 *
 * The key observation is the **gap**.
 *
 * Initially:
 *
 * ```text
 * gap = 0
 * ```
 *
 * After one iteration:
 *
 * ```text
 * fast gains 1 node on slow
 * ```
 *
 * because:
 *
 * ```text
 * 2 - 1 = 1
 * ```
 *
 * On a cycle of length 6, the gap evolves:
 *
 * ```text
 * 0
 * 1
 * 2
 * 3
 * 4
 * 5
 * 0
 * ```
 *
 * The moment the gap becomes 0 again, they occupy the same node.
 *
 * That's why Floyd's cycle detection works.
 *
 * The meeting node could be 1, 2, 3, 4, 5, or 6 depending on where they started
 * and how the non-cyclic part (if any) connects into the cycle. The algorithm
 * only cares that they **must eventually collide**. The exact meeting point is
 * secondary.
 *
 */
