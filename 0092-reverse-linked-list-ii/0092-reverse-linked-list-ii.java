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
        if(node==null || left==right) return node; //if [] or only 1 node to reverse

        if(pos==left-1) prev=node;//[1]

        if(pos==left) start=node;// [2]

        if(pos==right)
        {
            end=node.next;//[5]

            if(prev!=null) prev.next=node;

            node.next=null;//start reversing the SLL

            return node;
        }
    
       pos++;
       ListNode newHead = reverseBetween(node.next,left,right);
       pos--;

       if(pos>=left) //we will reverse the SLL until pos>=left
       {
        //reversing process
        node.next.next=node;
        node.next=null;
        //

        if(pos==left) start.next=end;//after [ 2 <- 3 ] ; doing [ 2 -> 5]
        return newHead;// we will return newHead till start node kyuki agar start node was the first node in og SLL  then reverse krke jo new head ayega vhi hamara new head hoga
       }
       
       return node;
       
    }
}
