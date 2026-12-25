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
    public ListNode oddEvenList(ListNode head) {
        // brut force M-2 | time O(n) | space O(n)
        // base case 
        if (head == null || head.next == null || head.next.next == null){
            return head;
        }

        // create list stores all elem of LL 
        List<Integer> list = new ArrayList<>();
        ListNode temp = head;
        while (temp != null){
            list.add(temp.val);
            temp = temp.next;
        } 

        // now overwrite val of LL in req manner 
        temp = head;
        int i = 0 ; 
        while (i < list.size()){
            temp.val = list.get(i);
            temp = temp.next;
            i += 2;
        }
        i = 1 ;
        while (i < list.size()){
            temp.val = list.get(i);
            temp = temp.next;
            i += 2;
        }
        return head;
    }
}