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
    public int pairSum(ListNode head) {
        List<Integer> list = new ArrayList<>();

        transform(head, list);

        int n = list.size(), sum, maxSum = Integer.MIN_VALUE;
        for (int i = 0; i <= (n / 2) - 1; i++) {
            int twin = list.get(n - 1 - i);
            sum = list.get(i) + twin;
            maxSum = Math.max(maxSum, sum);
        }

        return maxSum;
    }

    public void transform(ListNode head, List<Integer> list) {
        while (head != null) {
            list.add(head.val);
            head = head.next;
        }
    }
}