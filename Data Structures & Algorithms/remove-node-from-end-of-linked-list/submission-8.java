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
        ListNode dummy = new ListNode(0);
        dummy.next=head;
        ListNode current = head;
        int len = 0;
        while (current!=null) {
            current =current.next;
            len++;
        }
        if (len==0||len==1){
            return null;
        }
        current = dummy;
        for (int i=0;i<=(len-n-1);i++){
            current = current.next;
        }
        current.next= current.next.next;
        return dummy.next;

    }
}
