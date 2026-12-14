public class Solution {
    public boolean hasCycle(ListNode head) {

        // Start a slow and fast pointer
        ListNode slowPtr = head;
        ListNode fastPtr = head;

        while (slowPtr != null &&
               fastPtr != null &&
               fastPtr.next != null) {

            // Advance both the pointers
            slowPtr = slowPtr.next;
            fastPtr = fastPtr.next.next;

            // If they meet, we found a loop
            if (slowPtr == fastPtr) {
                return true;
            }
        }

        return false;
    }
}