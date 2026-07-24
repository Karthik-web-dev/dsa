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
    public ListNode reverseLL(ListNode head) {
        ListNode temp = head;
        ListNode prev = null;
        while (temp != null) {
            ListNode front = temp.next;
            temp.next = prev;
            prev = temp;
            temp = front;
        }
        return prev;
    }

    public ListNode middleNodeofLL(ListNode head) {
        ListNode slow = head;
        ListNode fast = slow;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
    }

    public int pairSum(ListNode head) {
        ListNode middleNode = middleNodeofLL(head);
        ListNode reversedHead = reverseLL(middleNode);
        ListNode temp1 = head;
        ListNode temp2 = reversedHead;
        int ans = Integer.MIN_VALUE;
        while (temp1 != null && temp2 != null) {
            int twin_sum = temp1.val + temp2.val;
            ans = Integer.max(twin_sum, ans);
            temp1 = temp1.next;
            temp2 = temp2.next;
        }
        return ans;
    }
}

/*
 * Method 1 : Extra Space ->
 * Reverse the list to obtain a true reversed copy, then traverse both
 * simunatenously to check the sum.
 *
 * Method 2 : O(1) space ->
 * Reverse the list from the middle indirectly disconnecting or splitting it at
 * the middle node then traverse together to compute.
 *
 */
