// clang-format off
// ============================================================================
// 203. 移除链表元素 - 方法一：虚拟头节点（哑结点）迭代
//
// 【题目描述】
// 给你一个链表的头节点 head 和一个整数 val ，请你删除链表中所有满足 Node.val == val 的节点，并返回 新的头节点 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,6,3,4,5,6], val = 6
// 输出：[1,2,3,4,5]
//
// 示例 2：
//
// 输入：head = [], val = 1
// 输出：[]
//
// 示例 3：
//
// 输入：head = [7,7,7,7], val = 7
// 输出：[]
//
// 提示：
//
// - 列表中的节点数目在范围 [0, 10^4] 内
//
// - 1
//
// - 0
//
// 【算法思路】
// 链表头节点本身的值也可能等于 val，如果直接删除头节点需要单独处理头指针变更。
// 在原链表 head 前添加一个虚拟头节点 dummy（令 dummy.next = head），使所有原链表节点都有统一的前驱节点。
// 用指针 pre 从 dummy 出发向后探测：若 pre.next.val == val 则执行 pre.next = pre.next.next 跳过该节点；否则 pre 前进一步。
//
// 【图示推演】
// 例：head = [1, 2, 6, 3], val = 6
//   dummy -> 1 -> 2 -> 6 -> 3 -> null
//   pre=dummy: next=1 != 6 -> pre 前移到 1
//   pre=1:     next=2 != 6 -> pre 前移到 2
//   pre=2:     next=6 == 6 -> 跳过 6 (2.next 指向 3)，pre 保持在 2
//   pre=2:     next=3 != 6 -> pre 前移到 3 -> 结束，返回 dummy.next = [1, 2, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历链表所有节点。
// 空间复杂度：O(1)，仅使用哑结点和常数个游标指针。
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
    public ListNode removeElements(ListNode head, int val) {
        // dummy 作为哨兵节点，避免头节点被删时的特殊边界判断
        ListNode dummy = new ListNode(-1, head);
        ListNode pre = dummy;
        while (pre.next != null) {
            // 只有后继节点保留时 pre 才向前走
            if (pre.next.val != val)
                pre = pre.next;
            else
                // 删除 pre.next，pre 位置不变以处理连续多个 val 的情况
                pre.next = pre.next.next;
        }
        return dummy.next;
    }
}