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
    public ListNode mergeNodes(ListNode head) {
        ListNode Modify = head.next;
        ListNode nextSum = Modify;

        while(nextSum!=null){
            int sum = 0;
            while(nextSum.val!=0){
                sum+=nextSum.val;
                nextSum = nextSum.next;
            }
            Modify.val = sum;
            nextSum = nextSum.next;
            Modify.next = nextSum;
            Modify = Modify.next;
        }
        return head.next;
    }
}