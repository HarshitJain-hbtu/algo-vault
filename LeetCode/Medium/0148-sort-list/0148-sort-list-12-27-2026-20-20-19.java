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
    public ListNode sortList(ListNode head) {
        // brut force | space O(n * log n) | space O(n)
        // intuation is copy LL into list and sort it and then overwrite 
        List<Integer> list = new ArrayList<>();
        ListNode temp = head ;
        while (temp != null){
            list.add(temp.val);
            temp = temp.next;
        }
        Collections.sort(list);
        temp = head;
        // overwrite the list 
        for (int num : list){
            temp.val = num;
            temp = temp.next;
        }
        return head;
    }
}