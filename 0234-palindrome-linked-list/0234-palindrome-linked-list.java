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
    public ListNode reverseList(ListNode head){
        if(head == null){
            return head;
        }

        ListNode prev = null;
        ListNode cur = head;

        while(cur!=null){
            ListNode temp = cur.next;//t = 2 --UPDATED--   //t=2
            cur.next = prev;//1.next=null    | 1-->Null|   //2.next=1  2-->1-->Null
            prev = cur;//prev=1              |         |   //prev=2
            cur = temp;//cur=2               |2-->2-->1|   //cur=2     2-->1
        }
        return prev;
    }
    public boolean isPalindrome(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;

        }
        ListNode List1 = head;
        ListNode List2 = reverseList(slow);

        while(List1!=null && List2!=null){
            if(List1.val!=List2.val){
                return false;
            }
            List1 = List1.next;
            List2 = List2.next;
        }
        return true;
    }
}