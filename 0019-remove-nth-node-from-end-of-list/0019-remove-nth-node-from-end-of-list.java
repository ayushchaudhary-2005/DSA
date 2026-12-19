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
        if(head.next==null){
            return null;
        }
        ListNode curr=head;
        int size=0;
        while(curr!=null){
            curr=curr.next;
            size++;
        }
        int count=size-n;
        if(count==0){
            head=head.next;
            return head;
        }
        int c=0;
        curr=head;
        while(c<count-1){
            c++;
            curr=curr.next;

        }
        curr.next=curr.next.next;
        return head;

    
        
    }
}