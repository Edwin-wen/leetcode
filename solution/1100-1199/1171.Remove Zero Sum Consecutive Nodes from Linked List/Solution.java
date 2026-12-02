// clang-format off
// ============================================================================
// 1171. 从链表中删去总和值为零的连续节点 - 方法一：前缀和 + 哈希表
//
// 【算法思路】
// 引入哑节点 dummy 指向 head（这样可以从头部开始消去零和段），如果两处前缀和相同，则中间夹着的连续节点和必为 0。
// 第一遍遍历链表，用哈希表 last 记录每个前缀和 s 最后一次出现的节点指针（后出现覆盖先出现）。
// 第二遍从 dummy 出发再次累加前缀和 s，直接将 cur.next 指向 last[s].next，一次性跳过中间和为 0 的所有连续节点。
//
// 【图示推演】
// head = [1, 2, -3, 3, 1]，加上 dummy(0) 后序列为 [0, 1, 2, -3, 3, 1]
// 第一遍扫描前缀和: 0@dummy, 1@node1, 3@node2, 0@node(-3), 3@node3, 4@node1
//   last = {0: node(-3), 1: node1, 3: node3, 4: node1}
// 第二遍扫描:
//   cur=dummy, s=0 -> dummy.next = last[0].next = node3 (跳过 1,2,-3)
//   cur=node3, s=3 -> node3.next = last[3].next = node1
//   cur=node1, s=4 -> node1.next = null -> 结果 [3, 1]
//
// 【复杂度分析】
// 时间复杂度 O(n)，链表仅需两次线性遍历；空间复杂度 O(n)，哈希表存储最多 n+1 个前缀和。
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
    public ListNode removeZeroSumSublists(ListNode head) {
        // 构建哑节点处理首部节点被删除的边界情况
        ListNode dummy = new ListNode(0, head);
        Map<Integer, ListNode> last = new HashMap<>();
        int s = 0;
        ListNode cur = dummy;
        // 第一遍遍历：后出现的同前缀和节点覆盖旧记录
        while (cur != null) {
            s += cur.val;
            last.put(s, cur);
            cur = cur.next;
        }
        s = 0;
        cur = dummy;
        // 第二遍遍历：直接将 cur.next 指向 last.get(s).next 消除零和段
        while (cur != null) {
            s += cur.val;
            cur.next = last.get(s).next;
            cur = cur.next;
        }
        return dummy.next;
    }
}