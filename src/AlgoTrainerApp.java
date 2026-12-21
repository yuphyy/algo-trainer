import linked_list.LinkedListTasks;
import linked_list.ListNode;

void main() {

    ListNode head = new ListNode(1, new ListNode(2, new ListNode(1, new ListNode(2))));

    System.out.println(LinkedListTasks.isPalindrome(head));
}