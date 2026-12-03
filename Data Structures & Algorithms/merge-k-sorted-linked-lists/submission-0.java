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
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> minQ = new PriorityQueue<>(
            Comparator.comparingInt(node -> node.val)
        );

        for(ListNode node : lists){
            if(node!=null){
                minQ.offer(node);
            }
        }

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while(!minQ.isEmpty()){
            ListNode smallest = minQ.poll();
            tail.next = smallest;
            tail = smallest;
            if(smallest.next!=null){
                ListNode next  = smallest.next;
                minQ.offer(next);
            }
        }

        return dummy.next;

    }
}
