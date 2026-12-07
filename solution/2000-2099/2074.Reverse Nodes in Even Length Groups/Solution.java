// clang-format off
// ============================================================================
// 2074. 反转偶数长度组的节点 - 方法一：模拟 + 链表局部反转
// 【题目描述】
// 给你一个链表的头节点 head 。
//
// 链表中的节点 按顺序 划分成若干 非空 组，这些非空组的长度构成一个自然数序列（1, 2, 3, 4, ...）。一个组的 长度 就是组中分配到的节点数目。换句话说：
//
// - 节点 1 分配给第一组
//
// - 节点 2 和 3 分配给第二组
//
// - 节点 4、5 和 6 分配给第三组，以此类推
//
// 注意，最后一组的长度可能小于或者等于 1 + 倒数第二组的长度 。
//
// 反转 每个 偶数 长度组中的节点，并返回修改后链表的头节点 head 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [5,2,6,3,9,1,7,3,8,4]
// 输出：[5,6,2,3,9,1,4,8,3,7]
// 解释：
// - 第一组长度为 1 ，奇数，没有发生反转。
// - 第二组长度为 2 ，偶数，节点反转。
// - 第三组长度为 3 ，奇数，没有发生反转。
// - 最后一组长度为 4 ，偶数，节点反转。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [1,1,0,6]
// 输出：[1,0,1,6]
// 解释：
// - 第一组长度为 1 ，没有发生反转。
// - 第二组长度为 2 ，节点反转。
// - 最后一组长度为 1 ，没有发生反转。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：head = [2,1]
// 输出：[2,1]
// 解释：
// - 第一组长度为 1 ，没有发生反转。
// - 最后一组长度为 1 ，没有发生反转。
//
// 提示：
//
// - 链表中节点数目范围是 [1, 10^5]
//
// - 0 <= Node.val <= 10^5
//
// 【算法思路】
// 先遍历一遍链表统计总结点数 n，随后使用哑结点 dummy 和前驱指针 prev 按自然数序列 l = 1, 2, 3, ... 依次处理完整组。
// 当 (1 + l) * l / 2 <= n 时当前组长度为 l，若 l 为偶数则调用 reverse(prev.next, l) 原地反转该组并接回后续节点；
// 然后 prev 向后移动 l 步指向下一组的前驱。最后计算剩余不足一组的节点数 left = n - l*(l-1)/2，若 left 为正偶数则再反转最后一组。
// 【图示推演】
// 示例: head = [5, 2, 6, 3, 9, 1, 7, 3, 8, 4], n = 10
// l=1 (奇): [5] 保持不变 -> prev 移至 5
// l=2 (偶): [2, 6] 反转为 [6, 2] -> 链表 [5, 6, 2, ...], prev 移至 2
// l=3 (奇): [3, 9, 1] 保持不变 -> prev 移至 1
// l=4 (偶): [7, 3, 8, 4] 反转为 [4, 8, 3, 7] -> 最终 [5, 6, 2, 3, 9, 1, 4, 8, 3, 7]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为链表节点数，每个节点至多被访问常数次。
// 空间复杂度：O(1)，仅使用常数额外指针变量。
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
    public ListNode reverseEvenLengthGroups(ListNode head) {
        int n = 0;
        // 先统计链表总长度 n，便于判断每个完整组和最后一组长度
        for (ListNode t = head; t != null; t = t.next) {
            ++n;
        }
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;
        int l = 1;
        // 依次处理所有完整组，当组长度 l 为偶数时原地反转该组
        for (; (1 + l) * l / 2 <= n && prev != null; ++l) {
            if (l % 2 == 0) {
                ListNode node = prev.next;
                prev.next = reverse(node, l);
            }
            for (int i = 0; i < l && prev != null; ++i) {
                prev = prev.next;
            }
        }
        // 计算最后一组剩余节点数 left，若为正偶数则反转最后一组
        int left = n - l * (l - 1) / 2;
        if (left > 0 && left % 2 == 0) {
            ListNode node = prev.next;
            prev.next = reverse(node, left);
        }
        return dummy.next;
    }

    private ListNode reverse(ListNode head, int l) {
        ListNode prev = null;
        ListNode cur = head;
        ListNode tail = cur;
        int i = 0;
        // 原地反转从 head 开始的 l 个节点，并将原头节点 tail 接回剩余链表
        while (cur != null && i < l) {
            ListNode t = cur.next;
            cur.next = prev;
            prev = cur;
            cur = t;
            ++i;
        }
        tail.next = cur;
        return prev;
    }
}