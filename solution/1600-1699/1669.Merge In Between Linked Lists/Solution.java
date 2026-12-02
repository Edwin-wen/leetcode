// clang-format off
// ============================================================================
// 1669. 合并两个链表 - 方法一：模拟
//
// 【算法思路】
// 用两个指针 p、q 均从 list1 头节点出发：p 前进 a - 1 步停在下标 a 的前驱节点，q 前进 b 步停在下标 b 的节点。
// 将 p.next 指向 list2 的头节点，然后沿着 list2 走到尾节点，将其 next 指向 q.next。
// 最后将 q.next 置空以断开被删除区间，返回 list1。
//
// 【图示推演】
// 示例：list1 = [10, 1, 13, 6, 9, 5], a = 3, b = 4, list2 = [100, 101]
//   p 停在下标 2（值 13），q 停在下标 4（值 9）
//   13.next -> 100 -> 101，再将 101.next -> q.next（值 5）
//   结果链表：[10, 1, 13, 100, 101, 5]
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n、m 分别为 list1 和 list2 的长度。
// 空间复杂度：O(1)，仅原地修改链表指针。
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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode p = list1, q = list1;
        // p 移动至下标 a 的前驱，q 移动至下标 b
        while (--a > 0) {
            p = p.next;
        }
        while (b-- > 0) {
            q = q.next;
        }
        // 将 list2 接在 p 后面并移动到 list2 尾节点
        p.next = list2;
        while (p.next != null) {
            p = p.next;
        }
        // 连接 list2 尾节点与 q.next，断开被删区间
        p.next = q.next;
        q.next = null;
        return list1;
    }
}