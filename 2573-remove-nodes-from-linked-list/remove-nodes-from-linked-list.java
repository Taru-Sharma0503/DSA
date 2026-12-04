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
    public ListNode removeNodes(ListNode head) {
        List<Integer> list = new ArrayList<>();
        getValues(head, list);

        if (list.size() == 0)
            return null;

        ListNode root = new ListNode(list.get(0));
        ListNode ans = root;
        int idx = 1;

        while (idx < list.size()) {
            ListNode node = new ListNode(list.get(idx));
            root.next = node;
            root = root.next;
            idx++;
        }

        return ans;
    }

    public void getValues(ListNode head, List<Integer> list) {
        Stack<Integer> stack = new Stack<>();
        ListNode root = head;
        while (root != null) {
            while (!stack.isEmpty() && root.val > stack.peek()) {
                stack.pop();
            }
            stack.push(root.val);
            root = root.next;
        }

        while (!stack.isEmpty()) {
            list.add(0, stack.pop());
        }
    }
}