package linked_list;

public class LinkedListTasks {

    /**
     * Returns the middle node: for an even length, the second of the two middle nodes.
     */
    public static ListNode findMiddle(ListNode head) {
        var slow = head;
        var fast = head;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }

        return slow;
    }

    public static ListNode reverse(ListNode head) {
        ListNode prev = null;
        var current = head;

        while (current != null) {
            var tmp = current.next;
            current.next = prev;
            prev = current;
            current = tmp;
        }

        return prev;
    }

    /**
     * Note: leaves the second half of the list reversed.
     */
    public static boolean isPalindrome(ListNode head) {
        var reversedHalf = reverse(findMiddle(head));

        var firstPart = head;
        var secondPart = reversedHalf;

        while (secondPart != null) {
            if (firstPart.val != secondPart.val) return false;
            firstPart = firstPart.next;
            secondPart = secondPart.next;
        }
        return true;
    }

}
