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
    public ListNode reverseList(ListNode head) {
        if(head==null || head.next==null)
        {
            return head;
        }
      return revrec(head,head.next);
    }
    public ListNode revrec(ListNode prev,ListNode curr)
    {
        if(curr.next==null)
        {
            curr.next=prev;
            prev.next=null;
            return curr;
        }
        
        ListNode temp =revrec(prev.next,curr.next);
        curr.next=prev;
        prev.next=null;
        return temp;
    }
}