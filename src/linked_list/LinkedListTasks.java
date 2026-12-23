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

    /**
     * Removes the n-th node from the end (n = 1 is the last node) in one pass and returns the head
     * of the resulting list, or null if the only node was removed. The list is modified in place.
     *
     * @throws IllegalArgumentException if n is less than 1 or greater than the list length
     */
    public static ListNode removeNthFromEnd(ListNode head, int n) {

        if (n < 1) throw new IllegalArgumentException("n must be >= 1, but was " + n);

        var fast = head;

        for (int i = 0; i < n; i++) {
            if (fast == null)
                throw new IllegalArgumentException("n must not exceed the list length " + i + ", but was " + n);
            fast = fast.next;
        }

        // фиктивный узел перед головой: удаление первого узла не становится особым случаем
        var dummy = new ListNode(0, head);
        var slow = dummy;

        // fast впереди slow на n + 1 узел: когда fast выйдет за конец, slow будет стоять перед удаляемым
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }

        slow.next = slow.next.next;

        return dummy.next;
    }

    /**
     * Returns the head of the merged list. Nodes from {@code first} take precedence on ties.
     * Both lists must be sorted in ascending order and must not share nodes.
     * Both are modified in place. A null head represents an empty list.
     */
    public static ListNode mergeSorted(ListNode first, ListNode second) {
        var dummy = new ListNode(0, null);
        var tail = dummy;

        while (first != null && second != null) {
            if (first.val <= second.val) {
                tail.next = first;
                first = first.next;
            } else {
                tail.next = second;
                second = second.next;
            }
            tail = tail.next;
        }

        tail.next = first != null ? first : second;
        return dummy.next;
    }

}
