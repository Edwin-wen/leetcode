// clang-format off
// ============================================================================
// 369. 给单链表加一 - 方法一：哑结点 + 寻找最后非 9 节点
//
// 【题目描述】
// 给定一个用链表表示的非负整数， 然后将这个整数 再加上 1 。
//
// 这些数字的存储是这样的：最高位有效的数字位于链表的首位 head 。
//
// 示例 1:
//
// 输入: head = [1,2,3]
// 输出: [1,2,4]
//
// 示例 2:
//
// 输入: head = [0]
// 输出: [1]
//
// 提示：
//
// - 链表中的节点数在 [1, 100] 的范围内。
//
// - 0 <= Node.val <= 9
//
// - 由链表表示的数字不包含前导零，除了零本身。
//
// 【算法思路】
// 链表高位在前、低位在后，加一产生的进位只会影响末尾连续的一段 9，
// 并使紧邻这段连续 9 左侧的那个非 9 数字加 1，而该位置右侧的所有 9 全部变为 0。
// 为了统一处理全为 9（如 9 -> 9 -> 9 进位成 1 -> 0 -> 0 -> 0）的情况，在 head 前增设值为 0 的虚拟头节点 dummy。
// 从头遍历链表，记录最后一个值不为 9 的节点 target（初值为 dummy）。
// 遍历结束后令 target.val += 1，并将其后的全部节点置 0；若 dummy.val 变为 1 则返回 dummy，否则返回 dummy.next。
//
// 【图示推演】
// 示例 1：dummy(0) -> 1 -> 2 -> 9 -> 9
//   扫描过程：最后一个非 9 节点为 2（target 指向 2）
//   target.val++ 并将其后节点归零：dummy(0) -> 1 -> 3 -> 0 -> 0
//   dummy.val == 0，返回 dummy.next 即 [1, 3, 0, 0]。
// 示例 2：dummy(0) -> 9 -> 9
//   扫描过程：无非 9 节点，target 仍指向 dummy
//   target.val++ 并将其后节点归零：dummy(1) -> 0 -> 0，返回 dummy 即 [1, 0, 0]。
//
// 【复杂度分析】
// 时间复杂度：O(n)，最多遍历链表两遍；空间复杂度：O(1)，仅使用常数个指针。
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
    public ListNode plusOne(ListNode head) {
        // 引入哑结点 dummy(0)，统一处理全 9 导致位数增加的情况
        ListNode dummy = new ListNode(0, head);
        ListNode target = dummy;
        while (head != null) {
            // 定位最右侧值不为 9 的节点作为进位终止点
            if (head.val != 9) {
                target = head;
            }
            head = head.next;
        }
        // 终止点加 1，其后所有节点均因进位归零
        ++target.val;
        target = target.next;
        while (target != null) {
            target.val = 0;
            target = target.next;
        }
        return dummy.val == 1 ? dummy : dummy.next;
    }
}