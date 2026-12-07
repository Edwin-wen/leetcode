// clang-format off
// ============================================================================
// 148. 排序链表 - 方法一：自顶向下归并排序
//
// 【题目描述】
// 给你链表的头结点 head ，请将其按 升序 排列并返回 排序后的链表 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [4,2,1,3]
// 输出：[1,2,3,4]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [-1,5,3,4,0]
// 输出：[-1,0,3,4,5]
//
// 示例 3：
//
// 输入：head = []
// 输出：[]
//
// 提示：
//
// - 链表中节点的数目在范围 [0, 5 * 10^4] 内
//
// - -10^5 <= Node.val <= 10^5
//
// 进阶：你可以在 O(n log n) 时间复杂度和常数级空间复杂度下，对链表进行排序吗？
//
// 【算法思路】
// 链表不支持随机访问，最适合采用归并排序以达到 O(n log n) 时间复杂度：
// 1. 递归边界：链表为空或仅有一个节点时已有序，直接返回；
// 2. 寻找中点并切分：初始化 slow = head, fast = head->next，使 slow 停在左半段尾节点，从 slow->next 断开成 l1 和 l2；
// 3. 递归排序 l1、l2，再用哑节点 dummy 线性合并两个有序链表。
//
// 【图示推演】
// 以 head = [4, 2, 1, 3] 为例：
// 切分: [4, 2, 1, 3] -> [4, 2] 和 [1, 3]
// 再分: [4, 2] -> [4] 和 [2] ──合并──> [2, 4]
//       [1, 3] -> [1] 和 [3] ──合并──> [1, 3]
// 最终合并: [2, 4] 与 [1, 3] -> 1 -> 2 -> 3 -> 4
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，共分治 log n 层，每层找中点与合并合计耗时 O(n)。
// 空间复杂度：O(log n)，主要为递归调用栈深度。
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
    public ListNode sortList(ListNode head) {
        // 边界检查：少于两个节点直接返回
        if (head == null || head.next == null) {
            return head;
        }
        // 快指针先走一步，使 slow 成为前半段尾节点
        ListNode slow = head, fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode l1 = head, l2 = slow.next;
        slow.next = null;
        // 断开后半段并分别递归排序
        l1 = sortList(l1);
        l2 = sortList(l2);
        ListNode dummy = new ListNode();
        ListNode tail = dummy;
        // 使用哑节点简化合并后的头节点定位
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                tail.next = l1;
                l1 = l1.next;
            } else {
                tail.next = l2;
                l2 = l2.next;
            }
            tail = tail.next;
        }
        tail.next = l1 != null ? l1 : l2;
        return dummy.next;
    }
}
