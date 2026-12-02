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

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     public int val;
 *     public ListNode next;
 *     public ListNode(int val=0, ListNode next=null) {
 *         this.val = val;
 *         this.next = next;
 *     }
 * }
 */
public class Solution {
    public ListNode MergeKLists(ListNode[] lists) {
        // 使用小根优先队列，以节点值作为优先级排序键
        PriorityQueue<ListNode, int> pq = new PriorityQueue<ListNode, int>();
        // 将每条非空链表的首节点加入优先队列
        foreach (var head in lists) {
            if (head != null) {
                pq.Enqueue(head, head.val);
            }
        }
        var dummy = new ListNode();
        var cur = dummy;
        while (pq.Count > 0) {
            // 每次取出值最小的候选节点接到结果链表尾部
            var node = pq.Dequeue();
            cur.next = node;
            cur = cur.next;
            // 如果当前节点有后继节点，将后继入队
            if (node.next != null) {
                pq.Enqueue(node.next, node.next.val);
            }
        }
        return dummy.next;
    }
}
