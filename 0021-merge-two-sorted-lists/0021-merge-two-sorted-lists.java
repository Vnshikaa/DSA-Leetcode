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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        
        ListNode l1=list1;
        ListNode l2=list2;
        ListNode newHead=new ListNode(-1);
        ListNode newhead=newHead;
        while(l1!=null && l2!=null){
            if(l1.val<l2.val){
                newhead.next=new ListNode(l1.val);
                l1=l1.next;
            }
            else{
                newhead.next=new ListNode(l2.val);
                l2=l2.next;
            }
            newhead=newhead.next;
        }
        if(l1!=null){
            newhead.next=l1;
        }
        if(l2!=null){
            newhead.next=l2;
        }
        return newHead.next;
    }
}