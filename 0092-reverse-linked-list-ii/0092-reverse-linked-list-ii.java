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
    int pos=1; //start from null
    ListNode prev=null;
    ListNode start=null;
    ListNode end=null;
    public ListNode reverseBetween(ListNode node, int left, int right) {
        if(node==null || left==right) return node;

        if(pos==left-1) prev=node;

        if(pos==left) start=node;

        if(pos==right)
        {
            end=node.next;
            if(prev!=null) prev.next=node;
            node.next=null;
            return node;
        }
    
       pos++;
       ListNode newHead = reverseBetween(node.next,left,right);
       pos--;

       if(pos>=left)
       {
        node.next.next=node;
        node.next=null;
        if(pos==left) start.next=end;;
        return newHead;
       }
       
       return node;
       
    }
}