// clang-format off
// ============================================================================
// 2181. 合并零之间的节点 - 方法一：模拟
// 【算法思路】
// 链表首尾节点均为 0，且不存在连续两个 0。只需一次遍历链表，用变量 s 累加相邻两个 0 之间的所有非零节点值。
// 使用虚拟头节点 dummy 和尾指针 tail 维护结果链表：每当遇到 0 时，创建值为 s 的新节点接到 tail 后方，移动 tail 并将 s 清零，最后返回 dummy.next。
// 【图示推演】
// 以 head = [0, 3, 1, 0, 4, 5, 2, 0] 为例：
// cur=3(≠0) -> s=3
// cur=1(≠0) -> s=4
// cur=0     -> 新建节点(4)接在 tail 后，s 归 0，结果链表: 4
// cur=4,5,2 -> s=4+5+2=11
// cur=0     -> 新建节点(11)接在 tail 后，s 归 0，结果链表: 4 -> 11
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为链表长度，每个节点仅遍历一次。
// 空间复杂度：O(1)（不计返回的新链表空间，若计入则为 O(n)）。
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
    public ListNode mergeNodes(ListNode head) {
        // 创建虚拟头节点 dummy 和尾指针 tail
        ListNode dummy = new ListNode();
        int s = 0;
        ListNode tail = dummy;
        // 从 head.next 开始遍历，跳过开头的 0
        for (ListNode cur = head.next; cur != null; cur = cur.next) {
            if (cur.val != 0) {
                // 累加相邻两个 0 之间的节点值
                s += cur.val;
            } else {
                // 遇到 0 时将区间和 s 构造成新节点接到链表尾部
                tail.next = new ListNode(s);
                tail = tail.next;
                s = 0;
            }
        }
        return dummy.next;
    }
}