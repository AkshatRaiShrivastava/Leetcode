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
    public ListNode deleteDuplicates(ListNode head) {
        if(head == null || head.next == null) return head;
        ListNode p1 = head;
        ListNode p2 = head.next;
        while(p2 != null){
            
            if(p1.val == p2.val){
                if(p2.next == null) p1.next = null;
                p2 = p2.next;
            }
            else {
                p1.next=p2;
                p1=p2;
                p2=p2.next;
            }
        }
        return head;
    }
}