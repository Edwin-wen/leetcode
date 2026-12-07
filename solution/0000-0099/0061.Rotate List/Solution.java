// clang-format off
// ============================================================================
// 61. 旋转链表 - 方法一：快慢指针 + 链表拼接
//
// 【题目描述】
// 给你一个链表的头节点 head ，旋转链表，将链表每个节点向右移动 k 个位置。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4,5], k = 2
// 输出：[4,5,1,2,3]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [0,1,2], k = 4
// 输出：[2,0,1]
//
// 提示：
//
// - 链表中节点的数目在范围 [0, 500] 内
//
// - -100 <= Node.val <= 100
//
// - 0 <= k <= 2 * 10^9
//
// 【算法思路】
// 链表长度为 n 时，向右旋转 k 个位置等价于旋转 k % n 个位置。
// 当节点数小于 2 或 k % n == 0 时链表结构不变；否则需要把倒数第 k 个节点作为新头节点。
// 先遍历统计总长度 n，再让快指针先走 k 步，随后快慢指针同步前进直到快指针到达尾节点。
// 此时慢指针恰好位于新头节点的前驱，断开 slow->next 并把尾节点连向原头节点即可。
//
// 【图示推演】
// 以 head = [1, 2, 3, 4, 5], k = 2 为例（n = 5, k % n = 2）：
// 1. 快指针先走 2 步：slow -> 1, fast -> 3
// 2. 同步走到尾节点：slow -> 3, fast -> 5
// 3. 记录 ans = 4，断开 3 -> None，连接 5 -> 1
// 4. 结果链表：4 -> 5 -> 1 -> 2 -> 3 -> None
//
// 【复杂度分析】
// 时间复杂度：O(n)，最多遍历链表两次；空间复杂度：O(1)，仅使用常数个指针变量。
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
    public ListNode rotateRight(ListNode head, int k) {
        // 少于两个节点的链表无需旋转，直接返回
        if (head == null || head.next == null) {
            return head;
        }
        ListNode cur = head;
        int n = 0;
        // 遍历统计链表总长度 n
        for (; cur != null; cur = cur.next) {
            n++;
        }
        // k 对 n 取模，避免大 k 带来的无效循环
        k %= n;
        if (k == 0) {
            return head;
        }
        ListNode fast = head;
        ListNode slow = head;
        // fast 先行 k 步，拉开与 slow 的距离
        while (k-- > 0) {
            fast = fast.next;
        }
        // 双指针同速移动至 fast 到达尾节点
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        // 保存新头节点，断开 slow.next 并将尾部连向原 head
        ListNode ans = slow.next;
        slow.next = null;
        fast.next = head;
        return ans;
    }
}