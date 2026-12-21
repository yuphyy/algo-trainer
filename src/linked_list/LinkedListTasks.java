package linked_list;

public class LinkedListTasks {

    public static ListNode findMiddle(ListNode head) {

        var left = head;
        var right = head;

        while (right!= null) {
            right = right.next.next;
            left = left.next;
        }

        return left;
    }

    public static ListNode reverse(ListNode head) {

        ListNode prev = null;

        var current = head;

        while(current != null){
            var tmp = current.next;
            current.next = prev;
            prev = current;
            current = tmp;
        }

        return prev;
    }

    public static boolean isPalindrom(ListNode head) {

        var current = head;

        var middle = findMiddle(current);
        var reverse = reverse(middle);

        var firstPart = head;
        var secondPart = reverse;

        while(firstPart != null && secondPart != null) {
            if(firstPart.val != secondPart.val) return false;
            else {
                firstPart = firstPart.next;
                secondPart = secondPart.next;
            }
        }
        return true;
    }


}
