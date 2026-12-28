/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
               if (n == 1 && head.next == null) return null;
       ListNode temp = head;
       ListNode curr = head;
       ListNode prev = head;

        for (int i = 0; i < n-1; i++){
            temp = temp.next;
        }
        
        if (temp.next == null){
            head = head.next;
            return head;
        }

        while (temp.next != null){
            if (curr != head) prev = prev.next;
            curr = curr.next;
            temp = temp.next;
        }

        prev.next = prev.next.next;
        return head;
        
    }
}