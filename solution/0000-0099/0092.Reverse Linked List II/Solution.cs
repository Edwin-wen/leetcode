// ============================================================================
// 92. 反转链表 II：一次遍历就地反转
//
// 【题目描述】
// 给你单链表的头指针 head 和两个整数 left 和 right ，其中 left 。请你反转从位置 left 到位置 right 的链表节点，返回 反转后的链表 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4,5], left = 2, right = 4
// 输出：[1,4,3,2,5]
//
// 示例 2：
//
// 输入：head = [5], left = 1, right = 1
// 输出：[5]
//
// 提示：
//
// - 链表中节点数目为 n
//
// - 1
//
// - -500
//
// - 1
//
// 进阶： 你可以使用一趟扫描完成反转吗？
//
// 【算法思路】
// 引入虚拟头节点 dummy 指向 head 以统一处理 left == 1（头节点参与反转）的边界情况。先让 pre 从 dummy 出发前进 left - 1 步，停在待反转区间的前驱节点位置。
// 记录区间前驱 p = pre 与原区间首节点 q = pre.next（反转后它将成为区间尾节点），随后从 cur = q 开始执行 right - left + 1 次标准的链表指针翻转，最后令 p.next 指向反转后的新头 pre、q.next 指向剩余未反转段的首节点 cur。
//
// 【图示推演】
// 示例：head = [1, 2, 3, 4, 5], left = 2, right = 4
// 1) 定位前驱：dummy -> 1(p) -> 2(q,cur) -> 3 -> 4 -> 5
// 2) 翻转 3 个节点 (2->3->4 变成 4->3->2)：
//    翻转后 pre = 4（新区间头）, cur = 5（后继段头）
// 3) 重新接线：
//    p.next = pre (1 -> 4),  q.next = cur (2 -> 5)
// 最终链表：1 -> 4 -> 3 -> 2 -> 5
//
// 【复杂度分析】
// 时间复杂度：O(n)，一趟遍历完成定位与反转；空间复杂度：O(1)。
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
    public ListNode ReverseBetween(ListNode head, int left, int right) {
        if (head.next == null || left == right) {
            return head;
        }
        // 创建虚拟头节点 dummy 指向 head，简化边界判断
        ListNode dummy = new ListNode(0, head);
        ListNode pre = dummy;
        for (int i = 0; i < left - 1; ++i) {
            pre = pre.next;
        }
        // 保存前驱节点 p 和将变成区段尾部的原起点 q
        ListNode p = pre;
        ListNode q = pre.next;
        ListNode cur = q;
        // 对长度为 right - left + 1 的区段执行原地指针反转
        for (int i = 0; i < right - left + 1; ++i) {
            ListNode t = cur.next;
            cur.next = pre;
            pre = cur;
            cur = t;
        }
        // 将反转后的子链表重新接回原链表的断点 p 与 cur 之间
        p.next = pre;
        q.next = cur;
        return dummy.next;
    }
}
