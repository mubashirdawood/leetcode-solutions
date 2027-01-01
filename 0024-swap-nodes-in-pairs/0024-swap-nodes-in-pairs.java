class Solution {
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        while (prev.next != null && prev.next.next != null) {
            // Identify the two nodes to swap
            ListNode first = prev.next;
            ListNode second = prev.next.next;

            // Swap the links
            first.next = second.next;
            second.next = first;
            prev.next = second;

            // Move prev forward to the end of the swapped pair
            prev = first;
        }

        return dummy.next;
    }
}