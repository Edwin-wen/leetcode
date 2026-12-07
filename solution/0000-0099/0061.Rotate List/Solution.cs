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
    public ListNode RotateRight(ListNode head, int k) {
        // 空链表或单节点链表旋转后不变，提前返回
        if (head == null || head.next == null) {
            return head;
        }
        var cur = head;
        int n = 0;
        // 先遍历统计链表节点总数 n
        while (cur != null) {
            cur = cur.next;
            ++n;
        }
        // 取模计算有效右移步数，若为 0 则无需旋转
        k %= n;
        if (k == 0) {
            return head;
        }
        var fast = head;
        var slow = head;
        // 快指针先行 k 步，保持 fast 领先 slow 共 k 步
        while (k-- > 0) {
            fast = fast.next;
        }
        // 双指针同步移动，fast 停在尾节点时 slow 恰为新尾节点
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        // 记录新头 slow.next，断尾并首尾相接完成旋转
        var ans = slow.next;
        slow.next = null;
        fast.next = head;
        return ans;
    }
}
