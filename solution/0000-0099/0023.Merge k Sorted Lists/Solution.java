// clang-format off
// ============================================================================
// 23. 合并 K 个升序链表 - 方法一：优先队列（小根堆）
//
// 【算法思路】
// 任意时刻，合并结果链表的下一个节点只可能是当前尚未耗尽的各条链表头节点之一。
// 使用小根堆维护至多 k 个候选头节点，初始将所有非空链表的头节点入堆。
// 每次从堆顶弹出值最小的节点接到结果链表尾部，若该节点存在后继则将其后继入堆，直到堆为空。
//
// 【图示推演】
// lists = [[1,4,5], [1,3,4], [2,6]]
//   初始入堆: pq = {1(表0), 1(表1), 2(表2)}
//   pop 1(表0) -> 接入结果[1],   入堆 4 -> pq = {1(表1), 2, 4}
//   pop 1(表1) -> 接入结果[1,1], 入堆 3 -> pq = {2, 3, 4}
//   pop 2(表2) -> 接入结果[1,1,2], 入堆 6 -> pq = {3, 4, 6} ...
//   最终串成完整升序链表: 1 -> 1 -> 2 -> 3 -> 4 -> 4 -> 5 -> 6
//
// 【复杂度分析】
// 时间复杂度：O(n log k)，其中 n 为所有链表节点总数，k 为链表条数，每个节点进出堆各一次。
// 空间复杂度：O(k)，小根堆中同时至多保存 k 条链表的当前头节点。
// ============================================================================
// clang-format on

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
        // 构建按节点值升序排列的小根堆
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> a.val - b.val);
        // 将所有非空链表的头节点入堆
        for (ListNode head : lists) {
            if (head != null) {
                pq.offer(head);
            }
        }
        ListNode dummy = new ListNode();
        ListNode cur = dummy;
        while (!pq.isEmpty()) {
            // 取出堆顶最小值节点
            ListNode node = pq.poll();
            // 把该节点的下一个节点重新加入堆中维持候选集
            if (node.next != null) {
                pq.offer(node.next);
            }
            cur.next = node;
            cur = cur.next;
        }
        return dummy.next;
    }
}