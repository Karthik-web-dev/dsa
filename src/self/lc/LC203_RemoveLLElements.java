class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

class Solution {
    public ListNode removeElements(ListNode head, int val) {
        if (head == null)
            return head;

        while (head != null && head.val == val) {
            head = head.next;
        }
        ListNode temp = head;
        while (temp != null && temp.next != null) {
            if (temp.next.val == val) {
                temp.next = temp.next.next;
                continue;
            }
            temp = temp.next;
        }
        return head;
    }
}

/*
 * What I learned:
 *
 * 1. Moving a pointer (temp = temp.next) does NOT modify the list.
 * Only changing links (temp.next = temp.next.next) modifies the list.
 *
 * 2. Head is a special case. If the head node itself has the target value,
 * it must be removed separately before traversing the rest of the list.
 *
 * 3. After deleting temp.next, do NOT advance temp immediately.
 * A new node has become temp.next and must be checked again.
 * Hence, advance temp only when no deletion occurs.
 *
 */
