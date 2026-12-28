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
        if(head == null){
            return null;
        }
        ListNode prevNode = null;
        ListNode nextNode = head;

        while(nextNode != null){
            ListNode tempNode = nextNode.next;
            nextNode.next = prevNode;
            prevNode = nextNode;
            nextNode = tempNode;
        }
        return prevNode;

    }
}
