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

    //easy soln => do it with 2 vars : curr and prev

    public ListNode reverseList(ListNode node) {
       if(node==null)
        {
            return null;
        }
       if(node.next==null)
       {
        return node;
       }
       ListNode newHead = reverseList(node.next);

       node.next.next=node;
       node.next=null;
       //passing the new Head to prev calls
       return newHead;
    }
    
}